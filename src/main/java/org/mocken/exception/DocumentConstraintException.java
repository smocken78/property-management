package org.mocken.exception;

public class DocumentConstraintException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DocumentConstraintException() {
		super();
	}
	
	public DocumentConstraintException(String info) {
		super(info);
	}
	
	public DocumentConstraintException (String info, Throwable t) {
		super(info,t);
	}

}
