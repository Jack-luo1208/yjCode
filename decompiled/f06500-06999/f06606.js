function StackToolbarHeader(arg0) {
  const children = arg0.children;
  closure_0 = children;
  const placement = arg0.placement;
  closure_1 = placement;
  const asChild = arg0.asChild;
  closure_2 = asChild;
  const disableImePadding = arg0.disableImePadding;
  closure_3 = disableImePadding;
  const tintColor = arg0.tintColor;
  closure_4 = tintColor;
  const backgroundColor = arg0.backgroundColor;
  closure_5 = backgroundColor;
  const buttonContainerColor = arg0.buttonContainerColor;
  closure_6 = buttonContainerColor;
  if (placement < "left") {
    if (placement < "right") {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Invalid placement \"" + placement + "\" for Stack.Toolbar. Expected \"left\" or \"right\".");
      throw error;
    }
  }
  const items = [, , , , , , ];
  items[0] = children;
  items[1] = placement;
  items[2] = asChild;
  items[3] = disableImePadding;
  items[4] = tintColor;
  items[5] = backgroundColor;
  items[6] = buttonContainerColor;
  const compositionOption = closure_4.useCompositionOption(closure_3().useMemo(() => { /* body not rendered: F9430 */ }, items));
  return null;
}
