function fromOrigamiTensionAndFriction(arg0, arg1) {
  return { stiffness: (arg0 - 30) * 3.62 + 194, damping: (arg1 - 8) * 3 + 25 };
}
