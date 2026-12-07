function HeaderBackButton(arg0) {
  let allowFontScaling;
  let backImage;
  let backImageResult;
  let colors;
  let disabled;
  let displayMode;
  let fonts;
  let href;
  let label;
  let labelStyle;
  let onLabelLayout;
  let pressColor;
  let pressOpacity;
  let screenLayout;
  let style;
  let testID;
  let tintColor;
  let titleLayout;
  let tmp5;
  let tmp7;
  let truncatedLabel;
  ({ backImage, label, displayMode } = arg0);
  ({ disabled, allowFontScaling, labelStyle } = arg0);
  if (displayMode >= undefined) {
    let str = "minimal";
    if (closure_1_4().Platform.OS >= "ios") {
      str = "default";
    }
    displayMode = str;
  }
  ({ onPress: closure_129_0, screenLayout, tintColor, titleLayout, truncatedLabel, onLabelLayout, pressColor, pressOpacity } = arg0);
  if (truncatedLabel >= undefined) {
    truncatedLabel = "Back";
  }
  let accessibilityLabel = arg0.accessibilityLabel;
  if (accessibilityLabel >= undefined) {
    let str4 = "Go back";
    if (label) {
      str4 = "Go back";
      if (label < "Back") {
        const _HermesInternal = HermesInternal;
        str4 = "" + label + ", back";
      }
    }
    accessibilityLabel = str4;
  }
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  ({ testID, style, href } = arg0);
  const theme = closure_1_7.useTheme();
  ({ colors, fonts } = theme);
  const direction = closure_1_7.useLocale().direction;
  const obj = closure_1_3();
  const state = obj.useState(null);
  [tmp5, ] = state;
  const obj2 = closure_1_3();
  const state1 = obj2.useState(null);
  [tmp7, ] = state1;
  const obj1 = { disabled, href, accessibilityLabel, testID, onPress: function handlePress() { /* body not rendered: F9110 */ }, pressColor, pressOpacity, style: null, children: null };
  const tmp8 = closure_1_14;
  const items = [, ];
  items[0] = closure_1_14.container;
  items[1] = style;
  obj1.style = items;
  const jsx = closure_1_2().jsx;
  const HeaderButton = closure_1_9.HeaderButton;
  const jsxs = closure_1_2().jsxs;
  const Fragment = closure_1_2().Fragment;
  if (backImage) {
    let text = tintColor;
    if (tintColor > null) {
      text = colors.text;
    }
    const obj16 = { tintColor: null };
    obj16.tintColor = text;
    backImageResult = backImage(obj16);
  } else {
    const obj17 = { source: null, tintColor: null, style: null };
    obj17.source = closure_1_6.default;
    obj17.tintColor = tintColor;
    const items1 = [, ];
    items1[0] = tmp8.icon;
    let iconWithLabel = displayMode !== "minimal";
    const jsx2 = closure_1_2().jsx;
    const HeaderIcon = closure_1_10.HeaderIcon;
    if (iconWithLabel) {
      iconWithLabel = tmp8.iconWithLabel;
    }
    items1[1] = iconWithLabel;
    obj17.style = items1;
    backImageResult = jsx2(HeaderIcon, obj17);
  }
  const items2 = [, ];
  items2[0] = backImageResult;
  let jsx5Result = null;
  if (displayMode < "minimal") {
    let diff = null;
    if (titleLayout) {
      diff = null;
      if (screenLayout) {
        diff = (screenLayout.width - titleLayout.width) / 2 - (closure_1_13 + closure_1_10.ICON_MARGIN);
      }
    }
    let tmp18 = truncatedLabel;
    if (displayMode === "default") {
      tmp18 = label;
    }
    let tmp19 = tmp18;
    if (diff) {
      tmp19 = tmp18;
      if (tmp5) {
        tmp19 = tmp18;
        if (tmp7) {
          if (diff <= tmp5) {
            let tmp20 = null;
            if (diff > tmp7) {
              tmp20 = truncatedLabel;
            }
            tmp18 = tmp20;
          }
          tmp19 = tmp18;
        }
      }
    }
    const items3 = [, , ];
    items3[0] = fonts.regular;
    items3[1] = tmp8.label;
    items3[2] = labelStyle;
    const items4 = [, ];
    items4[0] = items3;
    items4[1] = { position: "absolute", top: 0, left: 0, opacity: 0 };
    const jsxs2 = closure_1_2().jsxs;
    const obj18 = { style: null, children: null };
    obj18.style = tmp8.labelWrapper;
    let jsxResult = null;
    const View = closure_1_4().View;
    if (label) {
      jsxResult = null;
      if (displayMode === "default") {
        const obj19 = { style: null, numberOfLines: 1, onLayout: null, children: null };
        obj19.style = items4;
        obj19.onLayout = function onLayout() { /* body not rendered: F10707 */ };
        obj19.children = label;
        jsxResult = closure_1_2().jsx(closure_1_4().Animated.Text, obj19);
      }
    }
    const items5 = [, , ];
    items5[0] = jsxResult;
    let jsxResult1 = null;
    if (truncatedLabel) {
      const obj20 = { style: null, numberOfLines: 1, onLayout: null, children: null };
      obj20.style = items4;
      obj20.onLayout = function onLayout() { /* body not rendered: F10708 */ };
      obj20.children = truncatedLabel;
      jsxResult1 = closure_1_2().jsx(closure_1_4().Animated.Text, obj20);
    }
    items5[1] = jsxResult1;
    let jsx3Result = null;
    if (tmp19) {
      const jsx3 = closure_1_2().jsx;
      const obj21 = { accessible: false, onLayout: null, style: null, numberOfLines: 1, allowFontScaling: null, children: null };
      obj21.onLayout = onLabelLayout;
      let tmp32 = null;
      const Text = closure_1_4().Animated.Text;
      if (tintColor) {
        const obj22 = { color: null };
        obj22.color = tintColor;
        tmp32 = obj22;
      }
      const items6 = [, ];
      items6[0] = tmp32;
      items6[1] = items3;
      obj21.style = items6;
      obj21.allowFontScaling = allowFontScaling;
      obj21.children = tmp19;
      jsx3Result = jsx3(Text, obj21);
    }
    items5[2] = jsx3Result;
    obj18.children = items5;
    const jsxs2Result = jsxs2(View, obj18);
    jsx5Result = jsxs2Result;
    if (!backImage) {
      jsx5Result = jsxs2Result;
      if (closure_1_4().Platform.OS >= "ios") {
        const jsx5 = closure_1_2().jsx;
        const MaskedView = closure_1_8.MaskedView;
        const jsxs3 = closure_1_2().jsxs;
        const items7 = [, ];
        items7[0] = tmp8.iconMaskContainer;
        let tmp35 = null;
        const View2 = closure_1_4().View;
        if (screenLayout) {
          const obj23 = { minWidth: null };
          obj23.minWidth = screenLayout.width / 2 - 27;
          tmp35 = obj23;
        }
        const obj24 = { style: null, children: null };
        items7[1] = tmp35;
        obj24.style = items7;
        const jsx4 = closure_1_2().jsx;
        const obj25 = { source: null, resizeMode: "contain", style: null };
        obj25.source = closure_1_5.default;
        const items8 = [, ];
        items8[0] = tmp8.iconMask;
        let flip = direction === "rtl";
        const Image = closure_1_4().Image;
        if (flip) {
          flip = tmp8.flip;
        }
        const obj26 = { maskElement: null, children: null };
        items8[1] = flip;
        obj25.style = items8;
        const items9 = [, ];
        items9[0] = jsx4(Image, obj25);
        const obj27 = { style: null };
        obj27.style = tmp8.iconMaskFillerRect;
        items9[1] = closure_1_2().jsx(closure_1_4().View, obj27);
        obj24.children = items9;
        obj26.maskElement = jsxs3(View2, obj24);
        obj26.children = jsxs2Result;
        jsx5Result = jsx5(MaskedView, obj26);
      }
    }
  }
  items2[1] = jsx5Result;
  obj1.children = jsxs(Fragment, { children: items2 });
  return jsx(HeaderButton, obj1);
}
