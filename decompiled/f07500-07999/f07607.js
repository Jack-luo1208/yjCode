function Be(arg0) {
  const viewConstructor = new arg0.viewConstructor(arg0.buffer, arg0.byteOffset, arg0.bytesFilled / arg0.elementSize);
  return viewConstructor;
}
