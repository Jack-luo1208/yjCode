function f9591(arg0) {
  const isValidElementResult = closure_1_3().isValidElement(arg0);
  let tmp2 = !isValidElementResult;
  if (isValidElementResult) {
    tmp2 = arg0.type !== closure_1_5.LinkPreview && arg0.type !== tmp3.LinkMenu;
    const tmp4 = arg0.type !== closure_1_5.LinkPreview && arg0.type !== tmp3.LinkMenu;
  }
  return tmp2;
}
