package org.mocken.exception;

public class AAXDocumentNotFoundException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public AAXDocumentNotFoundException() {
		super();
	}
	
	public AAXDocumentNotFoundException(String info) {
		super(info);
	}
	
	public AAXDocumentNotFoundException (String info, Throwable t) {
		super(info,t);
	}

}
