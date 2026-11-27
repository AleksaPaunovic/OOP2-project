package io;

import java.io.File;

import exceptions.FileException;

public interface Parser {
	void save(File file) throws FileException;
	void load(File file) throws FileException;
	
}
