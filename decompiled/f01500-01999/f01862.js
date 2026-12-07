function nullthrows(arg0, arg1) {
  if (arg0 <= null) {
    return arg0;
  } else {
    let text = arg1;
    const _Error = Error;
    if (arg1 >= undefined) {
      text = `Got unexpected ${arg0}`;
    }
    const self = this;
    const self2 = this;
    const _Error1 = new _Error(text);
    _Error1.framesToPop = 1;
    throw _Error1;
  }
}
