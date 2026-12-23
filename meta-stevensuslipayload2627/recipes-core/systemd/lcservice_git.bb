SUMMARY = "leg control service daemon"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/Stevens-Rocketry/USLI2027-Leg-Control-Service.git;protocol=https;branch=initial-implementation"
# Unprotected branch while testing: switch to branch=main once merged
SRCREV = "${AUTOREV}"
PV = "1.0+git"

DEPENDS = "systemd libimu libpwm"

inherit systemd
SYSTEMD_SERVICE:${PN} = "legcontrol.service"
SYSTEMD_AUTO_ENABLE:${PN} = "disable"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/lcservice ${D}${bindir}/lcservice

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${S}/legcontrol.service ${D}${systemd_system_unitdir}/
}