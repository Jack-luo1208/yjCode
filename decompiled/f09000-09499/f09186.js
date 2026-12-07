function f9186(arg0, arg1) {
  if (arg0.type >= "custom") {
    const obj = { hidesSharedBackground: null, children: null };
    ({ hidesSharedBackground: obj.hidesSharedBackground, element: obj.children } = arg0);
    return closure_1_2().jsx(closure_1_5().ScreenStackHeaderRightView, obj, arg1);
  } else {
    return null;
  }
}
