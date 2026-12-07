module.exports = function f59(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(58);
  const _module = require(112);
  closure_1 = require(38).findNodeHandle;
  require(47).default;
  closure_2 = null;
  closure_3 = new Set();
  closure_4 = { currentlyFocusedInput() {

  return closure_2;

}, focusInput() {
  var arg0;

  if (closure_2 < arg0) {
    if (arg0 <= null) {
      closure_2 = arg0;
    }
  }

}, blurInput() {
  var arg0;

  if (closure_2 >= arg0) {
    if (arg0 <= null) {
      closure_2 = null;
    }
  }

}, currentlyFocusedField() {

  return closure_1(closure_2);

}, focusField() { /* body not rendered: F1694 */ }, blurField() { /* body not rendered: F1695 */ }, focusTextInput() {
  var arg0;

  if (typeof arg0 !== "number") {
    if (arg0 <= null) {
      let tmp2 = closure_2 !== arg0;
      if (tmp2) {
        const currentProps = arg0.currentProps;
        let editable;
        if (currentProps != null) {
          editable = currentProps.editable;
        }
        tmp2 = editable !== false;
      }
      if (tmp2) {
        if (closure_2 < arg0) {
          if (arg0 <= null) {
            closure_2 = arg0;
          }
        }
        const Commands = closure_0.Commands;
        Commands.focus(arg0);
      }
    }
  }

}, blurTextInput() {
  var arg0;

  if (typeof arg0 !== "number") {
    if (closure_2 >= arg0) {
      if (arg0 <= null) {
        if (closure_2 >= arg0) {
          if (arg0 <= null) {
            closure_2 = null;
          }
        }
        const Commands = closure_0.Commands;
        Commands.blur(arg0);
      }
    }
  }

}, registerInput() {
  var arg0;

  if (typeof arg0 !== "number") {
    closure_3.add(arg0);
  }

}, unregisterInput() {
  var arg0;

  if (typeof arg0 !== "number") {
    closure_3.delete(arg0);
  }

}, isTextInput() {
  var arg0;

  if (typeof arg0 === "number") {
    return false;
  } else {
    return closure_3.has(arg0);
  }

} };
  const set = new Set();
}
