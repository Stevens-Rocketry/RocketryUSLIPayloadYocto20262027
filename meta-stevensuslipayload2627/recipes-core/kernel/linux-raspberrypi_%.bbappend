FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append:rpi = " \
    file://imu-lsm6ds3trc-overlay.dts \
    file://iio.cfg \
    file://0001-iio-imu-st_lsm6dsx-restore-hw-timestamp-gain-for-pat.patch \
"

do_configure:prepend() {
    install -m 0644 ${UNPACKDIR}/imu-lsm6ds3trc-overlay.dts \
        ${S}/arch/${ARCH}/boot/dts/overlays/
}