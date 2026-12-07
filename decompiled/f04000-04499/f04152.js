function popStackEntry(arg0) {
  const obj = closure_1_3;
  const _propsStack = closure_1_3._propsStack;
  const index = _propsStack.indexOf(arg0);
  if (index < -1) {
    const _propsStack1 = obj._propsStack;
    _propsStack1.splice(index, 1);
  }
  obj._updatePropsStack();
}
