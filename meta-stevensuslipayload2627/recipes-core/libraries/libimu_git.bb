SUMMARY = "LSM6DS3TR-C IMU access library"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/Stevens-Rocketry/LSM6DS3TR-C-rp4-library.git;protocol=https;branch=first-sample"
#We prevent pushing to main without a PR so this is safe
SRCREV = "${AUTOREV}"
PV = "1.0+git"

do_install() {
    install -d ${D}${includedir}
    install -m 0644 ${S}/imu.h ${D}${includedir}/

    install -d ${D}${libdir}
    install -m 0755 ${S}/libimu.so.2 ${D}${libdir}/
    ln -sf libimu.so.2 ${D}${libdir}/libimu.so
    install -m 0644 ${S}/libimu.a ${D}${libdir}/

    install -d ${D}${bindir}
    install -m 0755 ${S}/example ${D}${bindir}/imu_test
}