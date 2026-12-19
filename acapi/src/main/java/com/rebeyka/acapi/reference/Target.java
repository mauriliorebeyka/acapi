package com.rebeyka.acapi.reference;

import java.util.List;

import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.gameflow.Play;

@FunctionalInterface
public interface Target {

    Playable getTarget(Play play);

    default Target index(int index) {
        return play -> {
            List<Playable> targets = play.getTargets();
            if (index < 0 || index >= targets.size()) {
                throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for targets list of size " + targets.size());
            }
            return targets.get(index);
        };
    }

    default Target origin() {
        return play -> play.getOrigin();
    }

    default Target stack() {
        return play -> play.getGame().getExecutionStack().pop(Playable.class);
    }

    default Target last() {
        return play -> {
            List<Playable> targets = play.getTargets();
            if (targets.isEmpty()) {
                throw new IllegalStateException("No targets available to retrieve the last one.");
            }
            return targets.get(targets.size() - 1);
        };
    }

    default List<Target> range(int start, int end) {
        return List.of(index(start), index(end));
    }
}
