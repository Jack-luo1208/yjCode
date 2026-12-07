function fromRect(arg0) {
  const tmp = closure_1_1;
  if (arg0) {
    const self2 = this;
    return new tmp(arg0.x, arg0.y, arg0.width, arg0.height);
  } else {
    const self = this;
    return new tmp();
  }
}
