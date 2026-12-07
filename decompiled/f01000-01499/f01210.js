function applyWithGuardIfNeeded(arg0, arg1, arg2) {
  const obj = closure_1_2;
  if (closure_1_2.inGuard()) {
    return arg0.apply(arg1, arg2);
  } else {
    obj.applyWithGuard(arg0, arg1, arg2);
    return null;
  }
}
