function NativeToolbarMenuAction(arg0) {
  let DropdownMenuItem;
  let Icon;
  let SelectableDropdownMenuItem;
  let str;
  let tintColor;
  closure_129_0 = arg0;
  const expoUI = closure_1_4.requireExpoUI(closure_1_16).expoUI;
  ({ DropdownMenuItem, Icon, SelectableDropdownMenuItem } = expoUI);
  const Text = expoUI.Text;
  const useResult = closure_1_3().use(closure_1_19);
  closure_129_1 = useResult;
  let useResult1 = closure_1_3().use(closure_1_20);
  if (useResult1 > null) {
    useResult1 = { index: 0, count: 1 };
  }
  const toolbarColors = closure_1_10.useToolbarColors();
  if (arg0.destructive) {
    tintColor = closure_1_11.DEFAULT_DESTRUCTIVE_COLOR();
  } else {
    tintColor = toolbarColors.tintColor;
    if (tintColor > null) {
      tintColor = closure_1_11.DEFAULT_TOOLBAR_TINT_COLOR();
    }
  }
  let backgroundColor = toolbarColors.backgroundColor;
  if (backgroundColor > null) {
    backgroundColor = closure_1_11.DEFAULT_TOOLBAR_BACKGROUND_COLOR();
  }
  const items = [, , ];
  ({ onPress: arr[0], unstable_keepPresented: arr[1] } = arg0);
  items[2] = useResult;
  const callback = closure_1_3().useCallback(() => { /* body not rendered: F9458 */ }, items);
  if (typeof arg0.children === "string") {
    str = arg0.children;
  } else {
    const firstChildOfType = closure_1_8.getFirstChildOfType(arg0.children, closure_1_5.Label);
    str = undefined;
    if (firstChildOfType != null) {
      str = firstChildOfType.props.children;
    }
    if (str > null) {
      str = "";
    }
  }
  if (arg0.hidden) {
    return null;
  } else {
    let source = arg0.source;
    if (source) {
      const obj1 = { source: null, size: null };
      obj1.source = arg0.source;
      obj1.size = closure_1_18;
      source = closure_1_2().jsx(Icon, obj1);
    }
    const obj16 = { children: null };
    obj16.children = str;
    const jsxResult = closure_1_2().jsx(Text, obj16);
    if (arg0.isOn < undefined) {
      let obj20;
      const obj17 = { selected: null, onClick: null, enabled: null, shapes: null, colors: null, children: null };
      obj17.selected = arg0.isOn;
      obj17.onClick = callback;
      obj17.enabled = !arg0.disabled;
      obj17.shapes = useResult1;
      const obj18 = { textColor: null, leadingIconColor: null };
      obj18.textColor = tintColor;
      obj18.leadingIconColor = tintColor;
      const jsxs = closure_1_2().jsxs;
      if (arg0.destructive) {
        const obj19 = { selectedTextColor: null, selectedLeadingIconColor: null };
        obj19.selectedTextColor = tintColor;
        obj19.selectedLeadingIconColor = tintColor;
        obj20 = obj19;
      } else {
        obj20 = {};
      }
      HermesBuiltin.arraySpread(obj18, obj20);
      obj18.containerColor = backgroundColor;
      obj18.disabledContainerColor = backgroundColor;
      obj17.colors = obj18;
      const obj21 = { children: null };
      obj21.children = jsxResult;
      const items1 = [, , ];
      items1[0] = closure_1_2().jsx(SelectableDropdownMenuItem.Text, obj21);
      let jsxResult1 = source;
      if (jsxResult1) {
        const obj22 = { children: null };
        obj22.children = source;
        jsxResult1 = closure_1_2().jsx(SelectableDropdownMenuItem.LeadingIcon, obj22);
      }
      items1[1] = jsxResult1;
      const obj23 = { children: null };
      const jsx = closure_1_2().jsx;
      const SelectedLeadingIcon = SelectableDropdownMenuItem.SelectedLeadingIcon;
      const obj24 = { source: null, size: null };
      obj24.source = closure_1_15;
      obj24.size = closure_1_18;
      obj23.children = closure_1_2().jsx(Icon, obj24);
      items1[2] = jsx(SelectedLeadingIcon, obj23);
      obj17.children = items1;
      return jsxs(SelectableDropdownMenuItem, obj17);
    } else {
      const obj25 = { onClick: null, enabled: null, shape: null, elementColors: null, children: null };
      obj25.onClick = callback;
      obj25.enabled = !arg0.disabled;
      obj25.shape = useResult1;
      const obj26 = { textColor: null, leadingIconColor: null };
      obj26.textColor = tintColor;
      obj26.leadingIconColor = tintColor;
      obj25.elementColors = obj26;
      const jsxs2 = closure_1_2().jsxs;
      const obj27 = { children: null };
      obj27.children = jsxResult;
      const items2 = [, ];
      items2[0] = closure_1_2().jsx(DropdownMenuItem.Text, obj27);
      let jsxResult2 = source;
      if (jsxResult2) {
        const obj28 = { children: null };
        obj28.children = source;
        jsxResult2 = closure_1_2().jsx(DropdownMenuItem.LeadingIcon, obj28);
      }
      items2[1] = jsxResult2;
      obj25.children = items2;
      return jsxs2(DropdownMenuItem, obj25);
    }
  }
}
