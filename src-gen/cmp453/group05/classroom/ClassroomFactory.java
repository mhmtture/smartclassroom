/**
 */
package cmp453.group05.classroom;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see cmp453.group05.classroom.ClassroomPackage
 * @generated
 */
public interface ClassroomFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ClassroomFactory eINSTANCE = cmp453.group05.classroom.impl.ClassroomFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Greenhouse</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Greenhouse</em>'.
	 * @generated
	 */
	Greenhouse createGreenhouse();

	/**
	 * Returns a new object of class '<em>Soil</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Soil</em>'.
	 * @generated
	 */
	Soil createSoil();

	/**
	 * Returns a new object of class '<em>Zone</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Zone</em>'.
	 * @generated
	 */
	Zone createZone();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ClassroomPackage getClassroomPackage();

} //ClassroomFactory
