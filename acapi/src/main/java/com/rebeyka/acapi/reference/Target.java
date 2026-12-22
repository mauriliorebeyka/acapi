package com.rebeyka.acapi.reference;

import java.util.List;

import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.gameflow.Play;

@FunctionalInterface
public interface Target {

    Playable getTarget(Play play);

    public static Target index(int index) {
        return play -> {
            List<Playable> targets = play.getTargets();
            if (index < 0 || index >= targets.size()) {
                throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for targets list of size " + targets.size());
            }
            return targets.get(index);
        };
    }

    public static Target origin() {
        return play -> play.getOrigin();
    }

    public static Target stack() {
        return play -> play.getGame().getExecutionStack().pop(Playable.class);
    }

    public static Target last() {
        return play -> {
            List<Playable> targets = play.getTargets();
            if (targets.isEmpty()) {
                throw new IllegalStateException("No targets available to retrieve the last one.");
            }
            return targets.get(targets.size() - 1);
        };
    }

    public static List<Target> range(int start, int end) {
        return List.of(index(start), index(end));
    }
}
