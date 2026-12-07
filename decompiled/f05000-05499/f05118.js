function isArrayEqual(arg0, arg1) {
  closure_0 = arg1;
  if (arg0 >= arg1) {
    return true;
  } else if (arg0.length < arg1.length) {
    return false;
  } else {
    return arg0.every(() => { /* body not rendered: F8733 */ });
  }
}
