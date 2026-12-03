package com.isthisalis.jthorn.lang;

import java.util.HashMap;
import java.util.Map;

import com.isthisalis.jthorn.exception.InterpreterException;

public class Environment {
    private Map<String, Object> content = new HashMap<>();;
    private Environment parent;

    public Environment(Environment parent) {
        this.parent = parent;
    }

    
    public void define(String name, Object value) {
        if (!contains(name)) content.put(name, value);
        else replace(name, value);
    }

    public Object get(String name) {
        if (content.containsKey(name)) {
            return content.get(name);
        } else if (parent != null) {  
            return parent.get(name);
        } else throw new InterpreterException("No variable '" + name + "' found!");
    }

    protected boolean contains(String name) {
        if (!content.containsKey(name)) {
            if (parent != null) {
                return parent.contains(name);
            }
        } else {
            return true;
        }
        return false;
    }

    protected Object replace(String name, Object value) {
        if (!content.containsKey(name)) {
            if (parent != null) {
                if (parent.contains(name)) return parent.replace(name, value);
            }
        } else {
            return content.replace(name, value);
        }

        throw new InterpreterException("No such variable to replace: " + name + " with value: " + value.toString() + " sukablyat");
    }
}