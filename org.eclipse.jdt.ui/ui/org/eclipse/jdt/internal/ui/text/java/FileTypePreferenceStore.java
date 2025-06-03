package org.eclipse.jdt.internal.ui.text.java;

import org.eclipse.jface.preference.IPreferenceStore;
import org.eclipse.jface.util.IPropertyChangeListener;

import org.eclipse.jdt.internal.corext.util.JavaModelUtil;

public class FileTypePreferenceStore implements IPreferenceStore {

	private String FileType = JavaModelUtil.DEFAULT_CU_SUFFIX;

	public final static String KEYNAME = "FILE_TYPE"; //$NON-NLS-1$

	@Override
	public void addPropertyChangeListener(IPropertyChangeListener listener) {
	}

	@Override
	public boolean contains(String name) {

		if(name.equals(KEYNAME))
			return true;
		return false;
	}

	@Override
	public void firePropertyChangeEvent(String name, Object oldValue,
			Object newValue) {
	}

	@Override
	public boolean getBoolean(String name) {
		return false;
	}

	@Override
	public boolean getDefaultBoolean(String name) {
		return false;
	}

	@Override
	public double getDefaultDouble(String name) {
		return 0;
	}

	@Override
	public float getDefaultFloat(String name) {
		return 0;
	}

	@Override
	public int getDefaultInt(String name) {
		return 0;
	}

	@Override
	public long getDefaultLong(String name) {
		return 0;
	}

	@Override
	public String getDefaultString(String name) {
		return null;
	}

	@Override
	public double getDouble(String name) {
		return 0;
	}

	@Override
	public float getFloat(String name) {
		return 0;
	}

	@Override
	public int getInt(String name) {
		return 0;
	}

	@Override
	public long getLong(String name) {
		return 0;
	}

	@Override
	public String getString(String name) {
		if(name.equals(KEYNAME))
			return this.FileType;
		return ""; //$NON-NLS-1$
	}

	@Override
	public boolean isDefault(String name) {
		return false;
	}

	@Override
	public boolean needsSaving() {
		return false;
	}

	@Override
	public void putValue(String name, String value) {

	}

	@Override
	public void removePropertyChangeListener(IPropertyChangeListener listener) {

	}

	@Override
	public void setDefault(String name, double value) {

	}

	@Override
	public void setDefault(String name, float value) {

	}

	@Override
	public void setDefault(String name, int value) {

	}

	@Override
	public void setDefault(String name, long value) {

	}

	@Override
	public void setDefault(String name, String defaultObject) {
		if(name.equals(KEYNAME))
			this.FileType = defaultObject;
	}

	@Override
	public void setDefault(String name, boolean value) {

	}

	@Override
	public void setToDefault(String name) {

	}

	@Override
	public void setValue(String name, double value) {

	}

	@Override
	public void setValue(String name, float value) {

	}

	@Override
	public void setValue(String name, int value) {

	}

	@Override
	public void setValue(String name, long value) {

	}

	@Override
	public void setValue(String name, String value) {
		if(name.equals(KEYNAME))
			this.FileType = value;

	}

	@Override
	public void setValue(String name, boolean value) {

	}

}