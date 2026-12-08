 /**
 */
package cmp453.group05.classroom;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Zone</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group05.classroom.Zone#getName <em>Name</em>}</li>
 *   <li>{@link cmp453.group05.classroom.Zone#getSoil <em>Soil</em>}</li>
 * </ul>
 *
 * @see cmp453.group05.classroom.ClassroomPackage#getZone()
 * @model
 * @generated
 */
public interface Zone extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see cmp453.group05.classroom.ClassroomPackage#getZone_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link cmp453.group05.classroom.Zone#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc --> m
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Soil</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Soil</em>' containment reference.
	 * @see #setSoil(Soil)
	 * @see cmp453.group05.classroom.ClassroomPackage#getZone_Soil()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Soil getSoil();

	/**
	 * Sets the value of the '{@link cmp453.group05.classroom.Zone#getSoil <em>Soil</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Soil</em>' containment reference.
	 * @see #getSoil()
	 * @generated
	 */
	void setSoil(Soil value);

} // Zone
