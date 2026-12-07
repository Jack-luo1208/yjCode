function f460(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp16;
  let tmp18;
  let tmp20;
  let tmp22;
  let tmp24;
  let tmp4;
  let tmp6;
  let tmp8;
  closure_14 = function InternalTextInput() { /* body not rendered: F4291 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F4292 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj13 = { default: null };
    obj13.default = _module1;
    tmp6 = obj13;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj14 = { default: null };
    obj14.default = _module2;
    tmp8 = obj14;
  } else {
    tmp8 = _module2;
  }
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj15 = { default: null };
    obj15.default = _module3;
    tmp10 = obj15;
  } else {
    tmp10 = _module3;
  }
  closure_2 = tmp10;
  const _module4 = require(dependencyMap[4]);
  if (!_module4) {
    const obj16 = { default: null };
    obj16.default = _module4;
    tmp12 = obj16;
  } else {
    tmp12 = _module4;
  }
  closure_3 = tmp12;
  const _module5 = require(dependencyMap[5]);
  if (!_module5) {
    const obj17 = { default: null };
    obj17.default = _module5;
    tmp14 = obj17;
  } else {
    tmp14 = _module5;
  }
  closure_4 = tmp14;
  const _module6 = require(dependencyMap[6]);
  if (!_module6) {
    const obj18 = { default: null };
    obj18.default = _module6;
    tmp16 = obj18;
  } else {
    tmp16 = _module6;
  }
  closure_5 = tmp16;
  const _module7 = require(dependencyMap[7]);
  if (!_module7) {
    const obj19 = { default: null };
    obj19.default = _module7;
    tmp18 = obj19;
  } else {
    tmp18 = _module7;
  }
  closure_6 = tmp18;
  const _module8 = require(dependencyMap[8]);
  if (!_module8) {
    const obj20 = { default: null };
    obj20.default = _module8;
    tmp20 = obj20;
  } else {
    tmp20 = _module8;
  }
  closure_7 = tmp20;
  const _module9 = require(dependencyMap[9]);
  if (!_module9) {
    const obj21 = { default: null };
    obj21.default = _module9;
    tmp22 = obj21;
  } else {
    tmp22 = _module9;
  }
  closure_8 = tmp22;
  const _module10 = require(dependencyMap[10]);
  closure_9 = _module10;
  closure_129_0 = _module10;
  closure_129_1 = undefined;
  if (!_module10) {
    const obj22 = {};
    closure_129_1 = obj22;
    if (_module10) {
      const _Object = Object;
      const keys = Object.keys(_module10);
      const item = keys.forEach(function() { /* body not rendered: F8434 */ });
    }
    obj22.default = _module10;
    tmp24 = obj22;
  } else {
    tmp24 = _module10;
  }
  closure_10 = tmp24;
  closure_11 = require(dependencyMap[11]);
  closure_12 = require(dependencyMap[12]).default;
  closure_13 = require(dependencyMap[12]).Commands;
  closure_15 = { done: "done", enter: "default", go: "go", next: "next", previous: "previous", search: "search", send: "send" };
  closure_16 = { decimal: "decimal-pad", email: "email-address", none: "default", numeric: "number-pad", search: "default", tel: "phone-pad", text: "default", url: "url" };
  closure_17 = { "additional-name": "name-middle", "address-line1": "postal-address-region", "address-line2": "postal-address-locality", bday: "birthdate-full", "bday-day": "birthdate-day", "bday-month": "birthdate-month", "bday-year": "birthdate-year", "cc-csc": "cc-csc", "cc-exp": "cc-exp", "cc-exp-month": "cc-exp-month", "cc-exp-year": "cc-exp-year", "cc-number": "cc-number", country: "postal-address-country", "current-password": "password", email: "email", "family-name": "name-family", "given-name": "name-given", "honorific-prefix": "name-prefix", "honorific-suffix": "name-suffix", name: "name", "new-password": "password-new", off: "off", "one-time-code": "sms-otp", "postal-code": "postal-code", sex: "gender", "street-address": "street-address", tel: "tel", "tel-country-code": "tel-country-code", "tel-national": "tel-national", username: "username" };
  class TextInput {
    constructor(arg0) {
      flag = global.allowFontScaling;
      ref = global.ref;
      if (flag >= undefined) {
        flag = true;
      }
      flag2 = global.rejectResponderTermination;
      if (flag2 >= undefined) {
        flag2 = true;
      }
      str = global.underlineColorAndroid;
      if (str >= undefined) {
        str = "transparent";
      }
      ({ autoComplete, textContentType, readOnly, editable, enterKeyHint, returnKeyType, inputMode, showSoftInputOnFocus, keyboardType } = global);
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0, allowFontScaling: 0, rejectResponderTermination: 0, underlineColorAndroid: 0, autoComplete: 0, textContentType: 0, readOnly: 0, editable: 0, enterKeyHint: 0, returnKeyType: 0, inputMode: 0, showSoftInputOnFocus: 0, keyboardType: 0 }));
      obj = { allowFontScaling: flag, rejectResponderTermination: flag2, underlineColorAndroid: str, editable: null, returnKeyType: null, keyboardType: null, showSoftInputOnFocus: null, autoComplete: null, textContentType: null };
      jsx = closure_1_11.jsx;
      tmp3 = closure_1_14;
      if (readOnly < undefined) {
        editable = !readOnly;
      }
      obj.editable = editable;
      if (enterKeyHint) {
        tmp4 = closure_1_15;
        returnKeyType = closure_1_15[enterKeyHint];
      }
      obj.returnKeyType = returnKeyType;
      if (inputMode) {
        tmp5 = closure_1_16;
        keyboardType = closure_1_16[inputMode];
      }
      obj.keyboardType = keyboardType;
      if (inputMode <= null) {
        str2 = "none";
        showSoftInputOnFocus = inputMode !== "none";
      }
      obj.showSoftInputOnFocus = showSoftInputOnFocus;
      tmp6 = closure_1_17[autoComplete];
      if (tmp6 > null) {
        tmp6 = autoComplete;
      }
      obj.autoComplete = tmp6;
      obj.textContentType = textContentType;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.forwardedRef = ref;
      return jsx(tmp3, obj);
    }
  }
  TextInput.displayName = "TextInput";
  TextInput.State = { blurTextInput: tmp18.default.blurTextInput, currentlyFocusedField: tmp18.default.currentlyFocusedField, currentlyFocusedInput: tmp18.default.currentlyFocusedInput, focusTextInput: tmp18.default.focusTextInput };
  const _default = tmp8.default;
  _default.create({ multilineDefault: { paddingTop: 5 } });
  closure_18 = { auto: "auto", bottom: "bottom", middle: "center", top: "top" };
  closure_19 = TextInput;
}
