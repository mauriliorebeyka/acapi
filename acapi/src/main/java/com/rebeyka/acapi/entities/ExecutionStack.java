package com.rebeyka.acapi.entities;

import java.util.Deque;
import java.util.LinkedList;

import com.google.common.reflect.TypeToken;
import com.rebeyka.acapi.actionables.ActionableReturn;

public class ExecutionStack {
	
	private Deque<ActionableReturn> stack;
	
	public ExecutionStack() {
		this.stack = new LinkedList<>();
	}
	
	public void push(ActionableReturn returnValue) {
		if (returnValue != null && !returnValue.isEmpty()) {
			stack.push(returnValue);
		}
	}
	
	public <T> T pop(Class<T> expectedType) {
		if (stack.isEmpty()) {
			throw new IllegalStateException("Execution stack is empty");
		}
		ActionableReturn returnValue = stack.pop();
		return returnValue.getValue(expectedType);
	}
	
	public <T> T pop(TypeToken<T> expectedType) {
		if (stack.isEmpty()) {
			throw new IllegalStateException("Execution stack is empty");
		}
		ActionableReturn returnValue = stack.pop();
		return returnValue.getValue(expectedType);
	}
	
	public <T> T peek(Class<T> expectedType) {
		if (stack.isEmpty()) {
			throw new IllegalStateException("Execution stack is empty");
		}
		ActionableReturn returnValue = stack.peek();
		return returnValue.getValue(expectedType);
	}
	
	public <T> T peek(TypeToken<T> expectedType) {
		if (stack.isEmpty()) {
			throw new IllegalStateException("Execution stack is empty");
		}
		ActionableReturn returnValue = stack.peek();
		return returnValue.getValue(expectedType);
	}
	
	public boolean isEmpty() {
		return stack.isEmpty();
	}
	
	public int size() {
		return stack.size();
	}
	
	public void clear() {
		stack.clear();
	}
}
