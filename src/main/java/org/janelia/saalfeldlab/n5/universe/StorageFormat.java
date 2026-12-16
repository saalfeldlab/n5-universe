package org.janelia.saalfeldlab.n5.universe;

/**
 * Use org.janelia.saalfeldlab.n5.universe.factory.StorageFormat instead.
 */
@Deprecated
public enum StorageFormat {

	ZARR(org.janelia.saalfeldlab.n5.universe.factory.StorageFormat.ZARR),
	ZARR3(org.janelia.saalfeldlab.n5.universe.factory.StorageFormat.ZARR3),
	ZARR2(org.janelia.saalfeldlab.n5.universe.factory.StorageFormat.ZARR2),
	N5(org.janelia.saalfeldlab.n5.universe.factory.StorageFormat.N5),
	HDF5(org.janelia.saalfeldlab.n5.universe.factory.StorageFormat.HDF5);

	org.janelia.saalfeldlab.n5.universe.factory.StorageFormat wrapped;
	StorageFormat(org.janelia.saalfeldlab.n5.universe.factory.StorageFormat fmt) {
		wrapped = fmt;
	}

	org.janelia.saalfeldlab.n5.universe.factory.StorageFormat unwrap() {

		return wrapped;
	}

}