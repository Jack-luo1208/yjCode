function f207(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() { /* body not rendered: F2857 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  class Alert {
    static alert(arg0, arg1, arg2, arg3) {
      closure_129_0 = importAll;
      _default = closure_1_0(closure_1_1[2]).default;
      if (_default) {
        str = global;
        closure_129_1 = _default.getConstants();
        if (!global) {
          str = "";
        }
        str2 = require;
        obj = { title: null, message: null, cancelable: false };
        obj.title = str;
        if (!require) {
          str2 = "";
        }
        obj.message = str2;
        if (importAll) {
          if (importAll.cancelable) {
            obj.cancelable = importAll.cancelable;
          }
        }
        tmp = importDefault;
        if (tmp) {
          num = 3;
          num2 = 0;
          substr = importDefault.slice(0, 3);
        } else {
          substr = [];
          substr[0] = { text: "OK" };
        }
        arr1 = substr.pop();
        closure_129_2 = arr1;
        arr2 = substr.pop();
        closure_129_3 = arr2;
        arr3 = substr.pop();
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
        showAlertResult = _default.showAlert(obj, function onError() { /* body not rendered: F7978 */ }, function onAction() { /* body not rendered: F7977 */ });
        return;
      } else {
        return;
      }
    }
    static prompt(arg0, arg1, arg2) {
      return;
    }
  }
  closure_2 = Alert;
}
