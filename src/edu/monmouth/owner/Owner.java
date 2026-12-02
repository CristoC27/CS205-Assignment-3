package edu.monmouth.owner;

import java.util.Objects;

public class Owner {
	private String name;
	private int yearOfBirth;
	
	public Owner(String name,int yearOfBirth) throws OwnerException  {
		setName(name);
		setYearOfBirth(yearOfBirth);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) throws OwnerException {
		if (name == null || name == "") {
			throw new OwnerException("Name field is empty or null");
		}
		else {
			this.name = name;
		}
	}

	public int getYearOfBirth() {
		return yearOfBirth;
	}

	public void setYearOfBirth(int yearOfBirth) throws OwnerException {
		if (yearOfBirth < 1000) {
			throw new OwnerException("Birth year is less than 1000");
		}
		else {
			this.yearOfBirth = yearOfBirth;
		}
	}

	@Override
	public int hashCode() {
		int result = name.hashCode();
		result = 31 * result + Integer.valueOf(yearOfBirth).hashCode();
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}
		else if(obj instanceof Owner) {
			Owner own = (Owner) obj;
			if (this.name.equals(own.name) && this.yearOfBirth == own.yearOfBirth) {
				return true;
			}
			else {
				return false;
			}
		}
		return false;
	}

	@Override
	public String toString() {
		return "Name: " + name + "| Birth Year: " + yearOfBirth;
	}
	
}
