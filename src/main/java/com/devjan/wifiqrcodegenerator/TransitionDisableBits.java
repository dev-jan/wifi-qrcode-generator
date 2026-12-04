package com.devjan.wifiqrcodegenerator;

/**
 * Represents possible Wi-Fi transition disable bits that are supported by the Wi-Fi QR code
 *
 * @author Guiorgy
 */
public enum TransitionDisableBits {
  NONE(0),
  WPA3_PERSONAL_ONLY(1),
  SAE_PK_ONLY(1 << 1),
  WPA3_ENTERPRISE(1 << 2),
  WI_FI_ENHANCED_OPEN(1 << 3);

  private int bits;

  TransitionDisableBits(int bits) {
    this.bits = bits;
  }

  public void add(TransitionDisableBits... tdbs) {
    for (TransitionDisableBits tdb : tdbs) {
      bits |= tdb.bits;
    }
  }

  public void remove(TransitionDisableBits... tdbs) {
    for (TransitionDisableBits tdb : tdbs) {
      bits &= ~tdb.bits;
    }
  }

  public void mask(TransitionDisableBits... tdbs) {
    for (TransitionDisableBits tdb : tdbs) {
      bits &= tdb.bits;
    }
  }

  public boolean has(TransitionDisableBits tdb) {
    return (bits & tdb.bits) == tdb.bits;
  }

  public String toHex() {
    return Integer.toHexString(bits).toUpperCase();
  }
}
