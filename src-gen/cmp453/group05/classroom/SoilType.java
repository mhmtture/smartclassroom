/**
 */
package cmp453.group05.classroom;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Soil Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see cmp453.group05.classroom.ClassroomPackage#getSoilType()
 * @model
 * @generated
 */
public enum SoilType implements Enumerator {
	/**
	 * The '<em><b>Clay</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CLAY_VALUE
	 * @generated
	 * @ordered
	 */
	CLAY(0, "Clay", "Clay"),

	/**
	 * The '<em><b>Loam</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #LOAM_VALUE
	 * @generated
	 * @ordered
	 */
	LOAM(1, "Loam", "Loam"),

	/**
	 * The '<em><b>Sandy</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SANDY_VALUE
	 * @generated
	 * @ordered
	 */
	SANDY(2, "Sandy", "Sandy");

	/**
	 * The '<em><b>Clay</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CLAY
	 * @model name="Clay"
	 * @generated
	 * @ordered
	 */
	public static final int CLAY_VALUE = 0;

	/**
	 * The '<em><b>Loam</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #LOAM
	 * @model name="Loam"
	 * @generated
	 * @ordered
	 */
	public static final int LOAM_VALUE = 1;

	/**
	 * The '<em><b>Sandy</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SANDY
	 * @model name="Sandy"
	 * @generated
	 * @ordered
	 */
	public static final int SANDY_VALUE = 2;

	/**
	 * An array of all the '<em><b>Soil Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final SoilType[] VALUES_ARRAY = new SoilType[] { CLAY, LOAM, SANDY, };

	/**
	 * A public read-only list of all the '<em><b>Soil Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<SoilType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Soil Type</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static SoilType get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			SoilType result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Soil Type</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static SoilType getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			SoilType result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Soil Type</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static SoilType get(int value) {
		switch (value) {
		case CLAY_VALUE:
			return CLAY;
		case LOAM_VALUE:
			return LOAM;
		case SANDY_VALUE:
			return SANDY;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private SoilType(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
		return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
		return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}

} //SoilType
