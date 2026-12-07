function ModelsScreen() {
  let Fragment;
  let activeModelId;
  let arr;
  let jsxs3;
  let jsxs4Result;
  let tResult1;
  let tmp4;
  let tmp5;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  ({ activeProviderId: closure_2, activeModelId } = app);
  closure_3 = activeModelId;
  closure_4 = app.setActiveModel;
  closure_5 = closure_2.useRouter();
  const obj2 = closure_0;
  const state = closure_0.useState([]);
  [arr, ] = state;
  const state1 = obj2.useState("");
  [tmp4, tmp5] = state1;
  const focusEffect = closure_2.useFocusEffect(obj2.useCallback(() => { /* body not rendered: F9972 */ }, []));
  const items = [];
  items[0] = arr;
  const memo = obj2.useMemo(() => { /* body not rendered: F9973 */ }, items);
  closure_9 = memo;
  const items1 = [, ];
  items1[0] = tmp4;
  items1[1] = memo;
  const memo1 = obj2.useMemo(function() { /* body not rendered: F9974 */ }, items1);
  const found = arr.find(function() { /* body not rendered: F9975 */ });
  let str = "";
  const obj = closure_2;
  if (found) {
    str = "";
    if (activeModelId) {
      const _HermesInternal = HermesInternal;
      str = "" + found.name + " \u00B7 " + activeModelId;
    }
  }
  const tmp9 = closure_11;
  const obj1 = { title: t("models.title"), subtitle: t("models.pickerSubtitle"), onBack() { /* body not rendered: F9976 */ }, children: null };
  const jsxs = closure_11.jsxs;
  const Screen = closure_7.Screen;
  const tmp10 = closure_5;
  const obj24 = { tone: "brand", style: null, children: null };
  const tmp11 = closure_10;
  const obj25 = { padding: closure_10.space.lg, gap: closure_10.space.sm };
  obj24.style = obj25;
  const tmp12 = closure_1;
  const jsxs2 = closure_11.jsxs;
  const Card = closure_5.Card;
  const items2 = [, , ];
  const obj26 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("models.current") };
  items2[0] = closure_11.jsx(closure_1.Text, obj26);
  const obj27 = { style: { color: theme.colors.ink, fontSize: theme.font.h2, fontWeight: "700" }, numberOfLines: 2, children: null };
  let tResult = str;
  const jsx = closure_11.jsx;
  const Text = closure_1.Text;
  if (!str) {
    tResult = t("models.noActive");
  }
  obj27.children = tResult;
  items2[1] = jsx(Text, obj27);
  const obj28 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 18 }, children: null };
  const jsx2 = tmp9.jsx;
  const Text2 = tmp12.Text;
  if (str) {
    tResult1 = t("models.currentHint");
  } else {
    tResult1 = t("models.noActiveHint");
  }
  obj28.children = tResult1;
  items2[2] = jsx2(Text2, obj28);
  obj24.children = items2;
  const items3 = [, , ];
  items3[0] = jsxs2(Card, obj24);
  let jsx3Result = null;
  if (memo.length > 0) {
    const obj29 = { value: null, onChangeText: null, placeholder: null, placeholderTextColor: null, accessibilityLabel: null, autoCapitalize: "none", autoCorrect: false, style: null };
    obj29.value = tmp4;
    obj29.onChangeText = tmp5;
    const jsx3 = tmp9.jsx;
    const TextInput = tmp12.TextInput;
    obj29.placeholder = t("models.searchPlaceholder");
    obj29.placeholderTextColor = theme.colors.ink3;
    obj29.accessibilityLabel = t("models.searchPlaceholder");
    const obj30 = { minHeight: null, borderRadius: 12, borderWidth: 1, borderColor: null, backgroundColor: null, color: null, paddingHorizontal: null, fontSize: null };
    obj30.minHeight = tmp11.MIN_TOUCH;
    obj30.borderColor = theme.colors.line;
    obj30.backgroundColor = theme.colors.surface;
    obj30.color = theme.colors.ink;
    obj30.paddingHorizontal = tmp11.space.md;
    obj30.fontSize = theme.font.body;
    obj29.style = obj30;
    jsx3Result = jsx3(TextInput, obj29);
  }
  items3[1] = jsx3Result;
  if (memo.length >= 0) {
    const obj31 = { style: null, children: null };
    const obj32 = { padding: null, gap: null };
    obj32.padding = tmp11.space.lg;
    obj32.gap = tmp11.space.md;
    obj31.style = obj32;
    const obj33 = { style: null, children: null };
    const obj34 = { color: null, fontSize: null, fontWeight: "700" };
    obj34.color = theme.colors.ink;
    obj34.fontSize = theme.font.body;
    obj33.style = obj34;
    const jsxs4 = tmp9.jsxs;
    const Card3 = tmp10.Card;
    const jsx7 = tmp9.jsx;
    const Text4 = tmp12.Text;
    obj33.children = t("models.emptyTitle");
    const items4 = [, , ];
    items4[0] = jsx7(Text4, obj33);
    const obj35 = { style: null, children: null };
    const obj36 = { color: null, fontSize: null, lineHeight: 19 };
    obj36.color = theme.colors.ink2;
    obj36.fontSize = theme.font.caption;
    obj35.style = obj36;
    const jsx8 = tmp9.jsx;
    const Text5 = tmp12.Text;
    obj35.children = t("models.emptyHint");
    items4[1] = jsx8(Text5, obj35);
    const obj37 = { label: null, onPress: null };
    const jsx9 = tmp9.jsx;
    const PrimaryButton2 = closure_6.PrimaryButton;
    obj37.label = t("models.manageProviders");
    obj37.onPress = function onPress() { /* body not rendered: F9977 */ };
    items4[2] = jsx9(PrimaryButton2, obj37);
    obj31.children = items4;
    jsxs4Result = jsxs4(Card3, obj31);
  } else if (memo1.length >= 0) {
    const obj38 = { style: null, children: null };
    const obj39 = { padding: null };
    obj39.padding = tmp11.space.lg;
    obj38.style = obj39;
    const obj40 = { style: null, children: null };
    const obj41 = { color: null, fontSize: null, textAlign: "center" };
    obj41.color = theme.colors.ink3;
    obj41.fontSize = theme.font.caption;
    obj40.style = obj41;
    const jsx5 = tmp9.jsx;
    const Card2 = tmp10.Card;
    const jsx6 = tmp9.jsx;
    const Text3 = tmp12.Text;
    obj40.children = t("models.searchEmpty");
    obj38.children = jsx6(Text3, obj40);
    jsxs4Result = jsx5(Card2, obj38);
  } else {
    const obj42 = { children: null };
    ({ jsxs: jsxs3, Fragment } = tmp9);
    const items5 = [, ];
    items5[0] = memo1.map(function() { /* body not rendered: F9978 */ });
    const obj43 = { label: null, onPress: null, variant: "secondary" };
    const jsx4 = tmp9.jsx;
    const PrimaryButton = closure_6.PrimaryButton;
    obj43.label = t("models.manageProviders");
    obj43.onPress = function onPress() { /* body not rendered: F9979 */ };
    items5[1] = jsx4(PrimaryButton, obj43);
    obj42.children = items5;
    jsxs4Result = jsxs3(Fragment, obj42);
  }
  items3[2] = jsxs4Result;
  obj1.children = items3;
  return jsxs(Screen, obj1);
}
