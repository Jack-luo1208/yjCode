module.exports = function f9(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  closure_5 = function setUpDOM() {

  const tmp = closure_4;
  if (!tmp) {
    closure_4 = true;
    closure_3.polyfillGlobal("DOMRect", () => {

  return closure_1(closure_2[1]).default;

});
    closure_3.polyfillGlobal("DOMRectReadOnly", () => {

  return closure_1(closure_2[2]).default;

});
    closure_3.polyfillGlobal("DOMRectList", () => {

  return closure_1(closure_2[3]).DOMRectList_public;

});
    closure_3.polyfillGlobal("HTMLCollection", () => {

  return closure_1(closure_2[4]).HTMLCollection_public;

});
    closure_3.polyfillGlobal("NodeList", function() {

  return closure_1(closure_2[5]).NodeList_public;

});
    closure_3.polyfillGlobal("Node", function() {

  return closure_1(closure_2[6]).ReadOnlyNode_public;

});
    closure_3.polyfillGlobal("Document", function() {

  return closure_1(closure_2[7]).ReactNativeDocument_public;

});
    closure_3.polyfillGlobal("CharacterData", function() {

  return closure_1(closure_2[8]).ReadOnlyCharacterData_public;

});
    closure_3.polyfillGlobal("Text", function() {

  return closure_1(closure_2[9]).ReadOnlyText_public;

});
    closure_3.polyfillGlobal("Element", function() {

  return closure_1(closure_2[10]).ReadOnlyElement_public;

});
    closure_3.polyfillGlobal("HTMLElement", function() {

  return closure_1(closure_2[11]).ReactNativeElement_public;

});
    closure_3.polyfillGlobal("Event", () => {

  return closure_1(closure_2[12]).default;

});
    closure_3.polyfillGlobal("EventTarget", () => {

  return closure_1(closure_2[13]).default;

});
    closure_3.polyfillGlobal("CustomEvent", () => {

  return closure_1(closure_2[14]).default;

});
    closure_0.RN$isNativeEventTargetEventDispatchingEnabled = function RN$isNativeEventTargetEventDispatchingEnabled() {

  const obj = closure_1(closure_2[15]);
  return obj.enableNativeEventTargetEventDispatching();

};
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  closure_3 = require(8);
  closure_4 = false;
}
