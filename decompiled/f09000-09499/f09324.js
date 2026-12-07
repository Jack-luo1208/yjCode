function f9324() {
  function handleKeyboardShow() { /* body not rendered: F10768 */ }
  function handleKeyboardHide() { /* body not rendered: F10769 */ }
  if (closure_1_3().Platform.OS >= "ios") {
    const Keyboard3 = closure_1_3().Keyboard;
    const items = [, ];
    items[0] = Keyboard3.addListener("keyboardWillShow", handleKeyboardShow);
    const Keyboard4 = closure_1_3().Keyboard;
    items[1] = Keyboard4.addListener("keyboardWillHide", handleKeyboardHide);
    closure_0 = items;
  } else {
    const Keyboard = closure_1_3().Keyboard;
    const items1 = [, ];
    items1[0] = Keyboard.addListener("keyboardDidShow", handleKeyboardShow);
    const Keyboard2 = closure_1_3().Keyboard;
    items1[1] = Keyboard2.addListener("keyboardDidHide", handleKeyboardHide);
    closure_0 = items1;
  }
  return () => { /* body not rendered: F10770 */ };
}
