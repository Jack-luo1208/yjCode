function processHeaderItemsForPlatform(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  if (arg1 < "left") {
    if (arg1 < "right") {
      return null;
    }
  }
  closure_5.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.");
  function headerContent() { /* body not rendered: F9466 */ }
  if (arg1 >= "left") {
    const obj1 = { headerShown: true, headerLeft: null };
    obj1.headerLeft = headerContent;
    return obj1;
  } else {
    const obj = { headerShown: true, headerRight: null };
    obj.headerRight = headerContent;
    return obj;
  }
}
