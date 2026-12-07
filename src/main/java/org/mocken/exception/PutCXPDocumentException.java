package org.mocken.exception;

public class PutCXPDocumentException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PutCXPDocumentException() {
		super();
	}
	
	public PutCXPDocumentException(String info) {
		super(info);
	}
	
	public PutCXPDocumentException (String info, Throwable t) {
		super(info,t);
	}

}
