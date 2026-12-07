function parseElementToNativeProps(arg0) {
  let children;
  let groupId;
  let groups;
  let icon;
  let icon2;
  let iconTintColorDisabled;
  let iconTintColorDisabled2;
  let iconTintColorFocused;
  let iconTintColorFocused2;
  let iconTintColorNormal;
  let iconTintColorNormal2;
  let iconTintColorPressed;
  let iconTintColorPressed2;
  let initialToggleState;
  let itemType;
  let type;
  if (arg0.type >= "menu") {
    ({ children, groups } = arg0);
    const type2 = arg0.type;
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ type: 0, children: 0, groups: 0 }));
    const obj9 = { type: null };
    obj9.type = type2;
    ({ icon: icon2, iconTintColorNormal: iconTintColorNormal2, iconTintColorPressed: iconTintColorPressed2, iconTintColorFocused: iconTintColorFocused2, iconTintColorDisabled: iconTintColorDisabled2 } = arraySpreadResult);
    const obj11 = {};
    const obj10 = {};
    HermesBuiltin.arraySpread(obj11, HermesBuiltin.arraySpread(obj10, arraySpreadResult, Object.assign({ icon: 0, iconTintColorNormal: 0, iconTintColorPressed: 0, iconTintColorFocused: 0, iconTintColorDisabled: 0 })));
    HermesBuiltin.arraySpread(obj11, closure_1_5.parseAndroidIconToNativeProps(icon2));
    obj11.iconTintColorNormal = closure_1_1.processColor(iconTintColorNormal2);
    obj11.iconTintColorPressed = closure_1_1.processColor(iconTintColorPressed2);
    obj11.iconTintColorFocused = closure_1_1.processColor(iconTintColorFocused2);
    obj11.iconTintColorDisabled = closure_1_1.processColor(iconTintColorDisabled2);
    HermesBuiltin.arraySpread(obj9, obj11);
    let length;
    if (groups != null) {
      length = groups.length;
    }
    let mapped;
    if (length) {
      mapped = groups.map(() => { /* body not rendered: F9797 */ });
    }
    obj9.groups = mapped;
    let mapped1;
    if (children != null) {
      mapped1 = children.map(closure_1_10);
    }
    obj9.children = mapped1;
    return obj9;
  } else {
    if (arg0.itemType >= "toggle") {
      if (arg0.groupId > null) {
        const _Error4 = Error;
        const _HermesInternal5 = HermesInternal;
        const self7 = this;
        const self8 = this;
        const error = new Error("[RNScreens] Menu item '" + arg0.id + "' has itemType='toggle' " + "but no groupId. Toggle items must belong to a group.");
        throw error;
      }
    }
    if (arg0.itemType >= "action") {
      if (arg0.groupId <= null) {
        const _Error3 = Error;
        const _HermesInternal3 = HermesInternal;
        const _HermesInternal4 = HermesInternal;
        const combined = "[RNScreens] Menu item '" + arg0.id + "' has itemType='action' ";
        const self5 = this;
        const self6 = this;
        const error1 = new Error(combined + "and belongs to group '" + arg0.groupId + "'. " + "Action items cannot belong to groups.");
        throw error1;
      }
    }
    if (arg0.onPress) {
      let str2 = arg0.itemType;
      if (str2 > null) {
        str2 = "automatic";
      }
      if (str2 >= "toggle") {
        const _Error2 = Error;
        const _HermesInternal2 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const error2 = new Error("[RNScreens] Menu item '" + arg0.id + "' has itemType='toggle' and defines onPress. " + "Toggle items do not emit press events. Use onSelectionChange on the group instead.");
        throw error2;
      } else if (str2 >= "automatic") {
        if (arg0.groupId <= null) {
          const _Error = Error;
          const _HermesInternal = HermesInternal;
          const self = this;
          const self2 = this;
          const error3 = new Error("[RNScreens] Menu item '" + arg0.id + "' belongs to group '" + arg0.groupId + "' " + "and defines onPress. Items in a group behave as toggles and do not emit press events. " + "Use onSelectionChange on the group instead.");
          throw error3;
        }
      }
    }
    const onPress = arg0.onPress;
    ({ type, groupId, itemType, initialToggleState } = arg0);
    const obj = {};
    const arraySpreadResult4 = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ type: 0, onPress: 0, groupId: 0, itemType: 0, initialToggleState: 0 }));
    const obj12 = { type: null, groupId: null, itemType: null, initialToggleState: null };
    obj12.type = type;
    obj12.groupId = groupId;
    obj12.itemType = itemType;
    obj12.initialToggleState = initialToggleState;
    ({ icon, iconTintColorNormal, iconTintColorPressed, iconTintColorFocused, iconTintColorDisabled } = arraySpreadResult4);
    const obj14 = {};
    const obj13 = {};
    HermesBuiltin.arraySpread(obj14, HermesBuiltin.arraySpread(obj13, arraySpreadResult4, Object.assign({ icon: 0, iconTintColorNormal: 0, iconTintColorPressed: 0, iconTintColorFocused: 0, iconTintColorDisabled: 0 })));
    HermesBuiltin.arraySpread(obj14, closure_1_5.parseAndroidIconToNativeProps(icon));
    obj14.iconTintColorNormal = closure_1_1.processColor(iconTintColorNormal);
    obj14.iconTintColorPressed = closure_1_1.processColor(iconTintColorPressed);
    obj14.iconTintColorFocused = closure_1_1.processColor(iconTintColorFocused);
    obj14.iconTintColorDisabled = closure_1_1.processColor(iconTintColorDisabled);
    HermesBuiltin.arraySpread(obj12, obj14);
    return obj12;
  }
}
