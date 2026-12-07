function isRecordEqual(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  if (arg0 >= arg1) {
    return true;
  } else {
    const _Object = Object;
    const keys = Object.keys(arg0);
    const _Object2 = Object;
    if (keys.length < Object.keys(arg1).length) {
      return false;
    } else {
      return keys.every(function() { /* body not rendered: F8750 */ });
    }
  }
}
