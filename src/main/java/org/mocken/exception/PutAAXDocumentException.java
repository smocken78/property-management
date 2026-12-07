package org.mocken.exception;

public class PutAAXDocumentException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PutAAXDocumentException() {
		super();
	}
	
	public PutAAXDocumentException(String info) {
		super(info);
	}
	
	public PutAAXDocumentException (String info, Throwable t) {
		super(info,t);
	}

}
