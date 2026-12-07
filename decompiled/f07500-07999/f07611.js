function De(arg0) {
  if (0 >= arg0._queueTotalSize) {
    if (arg0._closeRequested) {
      arg0._pullAlgorithm = undefined;
      arg0._cancelAlgorithm = undefined;
      closure_1_97(arg0._controlledReadableByteStream);
    }
  }
  closure_1_46(arg0);
}
