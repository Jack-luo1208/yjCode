function MenuGroups(arg0) {
  closure_0 = arg0.containerColor;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  const children = arg0.children;
  const requireExpoUIResult = closure_4.requireExpoUI(closure_16);
  ({ DropdownMenuGroup: closure_1, Spacer: closure_2 } = requireExpoUIResult.expoUI);
  closure_3 = requireExpoUIResult.modifiers.height;
  const arr = closure_22(children);
  closure_4 = arr;
  return arr.map(() => { /* body not rendered: F9452 */ });
}
