function setUpDOM() {
  const tmp = closure_1_4;
  if (!tmp) {
    closure_1_4 = true;
    closure_1_3.polyfillGlobal("DOMRect", () => { /* body not rendered: F7667 */ });
    closure_1_3.polyfillGlobal("DOMRectReadOnly", () => { /* body not rendered: F7668 */ });
    closure_1_3.polyfillGlobal("DOMRectList", () => { /* body not rendered: F7669 */ });
    closure_1_3.polyfillGlobal("HTMLCollection", () => { /* body not rendered: F7670 */ });
    closure_1_3.polyfillGlobal("NodeList", function() { /* body not rendered: F7671 */ });
    closure_1_3.polyfillGlobal("Node", function() { /* body not rendered: F7672 */ });
    closure_1_3.polyfillGlobal("Document", function() { /* body not rendered: F7673 */ });
    closure_1_3.polyfillGlobal("CharacterData", function() { /* body not rendered: F7674 */ });
    closure_1_3.polyfillGlobal("Text", function() { /* body not rendered: F7675 */ });
    closure_1_3.polyfillGlobal("Element", function() { /* body not rendered: F7676 */ });
    closure_1_3.polyfillGlobal("HTMLElement", function() { /* body not rendered: F7677 */ });
    closure_1_3.polyfillGlobal("Event", () => { /* body not rendered: F7678 */ });
    closure_1_3.polyfillGlobal("EventTarget", () => { /* body not rendered: F7679 */ });
    closure_1_3.polyfillGlobal("CustomEvent", () => { /* body not rendered: F7680 */ });
    closure_1_0.RN$isNativeEventTargetEventDispatchingEnabled = function RN$isNativeEventTargetEventDispatchingEnabled() { /* body not rendered: F7681 */ };
  }
}
