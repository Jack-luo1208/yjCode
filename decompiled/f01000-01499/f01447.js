function __guard(arg0) {
  if (this.__shouldPauseOnThrow()) {
    arg0();
  } else {
    arg0();
  }
}
