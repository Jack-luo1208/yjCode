function alert(arg0, arg1, arg2, arg3) {
  closure_129_0 = arg3;
  const _default = closure_1_0(closure_1_1[2]).default;
  if (_default) {
    let substr;
    let str = arg0;
    closure_129_1 = _default.getConstants();
    if (!arg0) {
      str = "";
    }
    let str2 = arg1;
    const obj = { title: null, message: null, cancelable: false };
    obj.title = str;
    if (!arg1) {
      str2 = "";
    }
    obj.message = str2;
    if (arg3) {
      if (arg3.cancelable) {
        obj.cancelable = arg3.cancelable;
      }
    }
    const tmp = arg2;
    if (tmp) {
      substr = arg2.slice(0, 3);
    } else {
      substr = [];
      substr[0] = { text: "OK" };
    }
    const arr1 = substr.pop();
    closure_129_2 = arr1;
    const arr2 = substr.pop();
    closure_129_3 = arr2;
    const arr3 = substr.pop();
    closure_129_4 = arr3;
    if (arr3) {
      obj.buttonNeutral = arr3.text || "";
    }
    if (arr2) {
      obj.buttonNegative = arr2.text || "";
    }
    if (arr1) {
      obj.buttonPositive = arr1.text || "OK";
    }
    _default.showAlert(obj, function onError() { /* body not rendered: F7978 */ }, function onAction() { /* body not rendered: F7977 */ });
  }
}
