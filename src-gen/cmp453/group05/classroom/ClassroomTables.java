/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /cmp453.group05.classroom/model/classroom.ecore
 * using:
 *   /cmp453.group05.classroom/model/classroom.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package cmp453.group05.classroom;

// import cmp453.group05.classroom.ClassroomPackage;
// import cmp453.group05.classroom.ClassroomTables;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * ClassroomTables provides the dispatch tables for the classroom for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class ClassroomTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(ClassroomPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group05_s_classroom = IdManager.getNsURIPackageId("http://www.hacettepe.edu.tr/cmp453/group05/classroom", null, ClassroomPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Greenhouse = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group05_s_classroom.getClassId("Greenhouse", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Soil = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group05_s_classroom.getClassId("Soil", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Zone = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group05_s_classroom.getClassId("Zone", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = ClassroomTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_SoilType = ClassroomTables.PACKid_http_c_s_s_www_hacettepe_edu_tr_s_cmp453_s_group05_s_classroom.getEnumerationId("SoilType");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Zone = TypeId.ORDERED_SET.getSpecializedId(ClassroomTables.CLSSid_Zone, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			ClassroomTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Greenhouse = new EcoreExecutorType(ClassroomPackage.Literals.GREENHOUSE, PACKAGE, 0);
		public static final EcoreExecutorType _Soil = new EcoreExecutorType(ClassroomPackage.Literals.SOİL, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _SoilType = new EcoreExecutorEnumeration(ClassroomPackage.Literals.SOİL_TYPE, PACKAGE, 0);
		public static final EcoreExecutorType _Zone = new EcoreExecutorType(ClassroomPackage.Literals.ZONE, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Greenhouse,
			_Soil,
			_SoilType,
			_Zone
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Greenhouse__Greenhouse = new ExecutorFragment(Types._Greenhouse, ClassroomTables.Types._Greenhouse);
		private static final ExecutorFragment _Greenhouse__OclAny = new ExecutorFragment(Types._Greenhouse, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Greenhouse__OclElement = new ExecutorFragment(Types._Greenhouse, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Soil__OclAny = new ExecutorFragment(Types._Soil, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Soil__OclElement = new ExecutorFragment(Types._Soil, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Soil__Soil = new ExecutorFragment(Types._Soil, ClassroomTables.Types._Soil);

		private static final ExecutorFragment _SoilType__OclAny = new ExecutorFragment(Types._SoilType, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SoilType__OclElement = new ExecutorFragment(Types._SoilType, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SoilType__OclEnumeration = new ExecutorFragment(Types._SoilType, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _SoilType__OclType = new ExecutorFragment(Types._SoilType, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _SoilType__SoilType = new ExecutorFragment(Types._SoilType, ClassroomTables.Types._SoilType);

		private static final ExecutorFragment _Zone__OclAny = new ExecutorFragment(Types._Zone, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Zone__OclElement = new ExecutorFragment(Types._Zone, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Zone__Zone = new ExecutorFragment(Types._Zone, ClassroomTables.Types._Zone);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Greenhouse__zones = new EcoreExecutorProperty(ClassroomPackage.Literals.GREENHOUSE__ZONES, Types._Greenhouse, 0);

		public static final ExecutorProperty _Soil__TargetMoissure = new EcoreExecutorProperty(ClassroomPackage.Literals.SOİL__TARGET_MOİSSURE, Types._Soil, 0);
		public static final ExecutorProperty _Soil__Type = new EcoreExecutorProperty(ClassroomPackage.Literals.SOİL__TYPE, Types._Soil, 1);
		public static final ExecutorProperty _Soil__criticalMoisture = new EcoreExecutorProperty(ClassroomPackage.Literals.SOİL__CRİTİCAL_MOİSTURE, Types._Soil, 2);
		public static final ExecutorProperty _Soil__Zone__soil = new ExecutorPropertyWithImplementation("Zone", Types._Soil, 3, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.ZONE__SOİL));

		public static final ExecutorProperty _Zone__Name = new EcoreExecutorProperty(ClassroomPackage.Literals.ZONE__NAME, Types._Zone, 0);
		public static final ExecutorProperty _Zone__soil = new EcoreExecutorProperty(ClassroomPackage.Literals.ZONE__SOİL, Types._Zone, 1);
		public static final ExecutorProperty _Zone__Greenhouse__zones = new ExecutorPropertyWithImplementation("Greenhouse", Types._Zone, 2, new EcoreLibraryOppositeProperty(ClassroomPackage.Literals.GREENHOUSE__ZONES));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Greenhouse =
			{
				Fragments._Greenhouse__OclAny /* 0 */,
				Fragments._Greenhouse__OclElement /* 1 */,
				Fragments._Greenhouse__Greenhouse /* 2 */
			};
		private static final int /*@NonNull*/ [] __Greenhouse = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Soil =
			{
				Fragments._Soil__OclAny /* 0 */,
				Fragments._Soil__OclElement /* 1 */,
				Fragments._Soil__Soil /* 2 */
			};
		private static final int /*@NonNull*/ [] __Soil = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SoilType =
			{
				Fragments._SoilType__OclAny /* 0 */,
				Fragments._SoilType__OclElement /* 1 */,
				Fragments._SoilType__OclType /* 2 */,
				Fragments._SoilType__OclEnumeration /* 3 */,
				Fragments._SoilType__SoilType /* 4 */
			};
		private static final int /*@NonNull*/ [] __SoilType = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Zone =
			{
				Fragments._Zone__OclAny /* 0 */,
				Fragments._Zone__OclElement /* 1 */,
				Fragments._Zone__Zone /* 2 */
			};
		private static final int /*@NonNull*/ [] __Zone = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Greenhouse.initFragments(_Greenhouse, __Greenhouse);
			Types._Soil.initFragments(_Soil, __Soil);
			Types._SoilType.initFragments(_SoilType, __SoilType);
			Types._Zone.initFragments(_Zone, __Zone);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Greenhouse__Greenhouse = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Greenhouse__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Greenhouse__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Soil__Soil = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Soil__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Soil__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SoilType__SoilType = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SoilType__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SoilType__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SoilType__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SoilType__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Zone__Zone = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Zone__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Zone__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Greenhouse__Greenhouse.initOperations(_Greenhouse__Greenhouse);
			Fragments._Greenhouse__OclAny.initOperations(_Greenhouse__OclAny);
			Fragments._Greenhouse__OclElement.initOperations(_Greenhouse__OclElement);

			Fragments._Soil__OclAny.initOperations(_Soil__OclAny);
			Fragments._Soil__OclElement.initOperations(_Soil__OclElement);
			Fragments._Soil__Soil.initOperations(_Soil__Soil);

			Fragments._SoilType__OclAny.initOperations(_SoilType__OclAny);
			Fragments._SoilType__OclElement.initOperations(_SoilType__OclElement);
			Fragments._SoilType__OclEnumeration.initOperations(_SoilType__OclEnumeration);
			Fragments._SoilType__OclType.initOperations(_SoilType__OclType);
			Fragments._SoilType__SoilType.initOperations(_SoilType__SoilType);

			Fragments._Zone__OclAny.initOperations(_Zone__OclAny);
			Fragments._Zone__OclElement.initOperations(_Zone__OclElement);
			Fragments._Zone__Zone.initOperations(_Zone__Zone);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Greenhouse = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Greenhouse__zones
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Soil = {
			ClassroomTables.Properties._Soil__TargetMoissure,
			ClassroomTables.Properties._Soil__Type,
			ClassroomTables.Properties._Soil__criticalMoisture,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SoilType = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Zone = {
			ClassroomTables.Properties._Zone__Name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ClassroomTables.Properties._Zone__soil
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Greenhouse__Greenhouse.initProperties(_Greenhouse);
			Fragments._Soil__Soil.initProperties(_Soil);
			Fragments._SoilType__SoilType.initProperties(_SoilType);
			Fragments._Zone__Zone.initProperties(_Zone);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _SoilType__Clay = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SOİL_TYPE.getEEnumLiteral("Clay"), Types._SoilType, 0);
		public static final EcoreExecutorEnumerationLiteral _SoilType__Loam = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SOİL_TYPE.getEEnumLiteral("Loam"), Types._SoilType, 1);
		public static final EcoreExecutorEnumerationLiteral _SoilType__Sandy = new EcoreExecutorEnumerationLiteral(ClassroomPackage.Literals.SOİL_TYPE.getEEnumLiteral("Sandy"), Types._SoilType, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _SoilType = {
			_SoilType__Clay,
			_SoilType__Loam,
			_SoilType__Sandy
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._SoilType.initLiterals(_SoilType);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ClassroomTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new ClassroomTables();
	}

	private ClassroomTables() {
		super(ClassroomPackage.eNS_URI);
	}
}
