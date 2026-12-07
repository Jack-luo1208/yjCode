function _setBottom(arg0) {
  const obj = closure_1_0;
  let flag = closure_1_0.props.enabled;
  if (flag > null) {
    flag = true;
  }
  obj._bottom = arg0;
  if (flag) {
    const obj1 = { bottom: null };
    obj1.bottom = arg0;
    obj.setState(obj1);
  }
}
