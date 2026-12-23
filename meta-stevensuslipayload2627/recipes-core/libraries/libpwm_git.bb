SUMMARY = "Userspace library for Linux PWM devices"
HOMEPAGE = "https://git.kernel.org/pub/scm/linux/kernel/git/ukleinek/libpwm.git"
LICENSE = "LGPL-2.1-only & 0BSD"
LICENSE:${PN} = "LGPL-2.1-only"
LICENSE:${PN}-tools = "0BSD"
LIC_FILES_CHKSUM = "file://COPYING;md5=41d65f310284fe1f2945ea9c57f297c7"

# kernel.googlesource.com is a mirror of git.kernel.org
SRC_URI = "git://kernel.googlesource.com/pub/scm/linux/kernel/git/ukleinek/libpwm;protocol=https;branch=main"
# Third-party code, so pin it: this is tag v1.0-rc2
SRCREV = "7e51859bcc90a61d4ba46a626c48d85c1e4c13ba"
PV = "1.0+git"

inherit autotools

# Keep the command line tools out of the library package
PACKAGES =+ "${PN}-tools"
FILES:${PN}-tools = "${bindir}"