function HomeScreen() {
  let activeModelId;
  let arr;
  let jsx3Result;
  let jsx8Result;
  let tResult1;
  let tmp14;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  ({ activeProviderId: closure_2, activeModelId } = app);
  closure_3 = closure_2.useRouter();
  const state = closure_0.useState([]);
  [arr, ] = state;
  const focusEffect = closure_2.useFocusEffect(closure_0.useCallback(function() { /* body not rendered: F9937 */ }, []));
  const found = arr.find(() => { /* body not rendered: F9938 */ });
  let str = "";
  const obj = closure_2;
  const obj2 = closure_0;
  if (found) {
    str = "";
    if (activeModelId) {
      const _HermesInternal = HermesInternal;
      str = "" + found.name + " \u00B7 " + activeModelId;
    }
  }
  const obj3 = closure_11;
  const obj1 = { title: null, subtitle: null, children: null };
  const reduced = arr.reduce(function() { /* body not rendered: F9939 */ }, 0);
  const jsxs = closure_11.jsxs;
  const Screen = closure_7.Screen;
  obj1.title = t("home.title");
  obj1.subtitle = t("home.subtitle");
  const obj32 = { tone: "brand", style: null, children: null };
  const tmp8 = closure_10;
  const obj33 = { padding: closure_10.space.xl, gap: closure_10.space.md };
  obj32.style = obj33;
  const tmp9 = closure_1;
  const jsxs2 = closure_11.jsxs;
  const Card = closure_5.Card;
  const items = [, , , , , , ];
  const obj34 = { style: { color: theme.colors.brand, fontSize: theme.font.micro, fontWeight: "700", letterSpacing: 1.4 }, children: t("home.eyebrow") };
  items[0] = closure_11.jsx(closure_1.Text, obj34);
  const obj35 = { style: null, children: t("home.greeting") };
  const obj36 = { color: theme.colors.ink, fontSize: theme.font.h1 + 2, fontWeight: "700", letterSpacing: -0.4 };
  obj35.style = obj36;
  items[1] = closure_11.jsx(closure_1.Text, obj35);
  const obj37 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("home.currentModel") };
  items[2] = closure_11.jsx(closure_1.Text, obj37);
  const obj38 = { style: { color: theme.colors.ink, fontSize: theme.font.h2, fontWeight: "700" }, numberOfLines: 2, children: null };
  let tResult = str;
  const jsx = closure_11.jsx;
  const Text = closure_1.Text;
  const tmp7 = closure_5;
  if (!str) {
    tResult = t("home.noModel");
  }
  obj38.children = tResult;
  items[3] = jsx(Text, obj38);
  const obj39 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: null };
  const jsx2 = obj3.jsx;
  const Text2 = tmp9.Text;
  if (str) {
    tResult1 = t("home.modelReadyHint");
  } else {
    tResult1 = t("home.noModelHint");
  }
  obj39.children = tResult1;
  items[4] = jsx2(Text2, obj39);
  const obj40 = { style: { flexDirection: "row", gap: tmp8.space.sm, flexWrap: "wrap" }, children: null };
  const jsx3 = obj3.jsx;
  const tmp12 = closure_6;
  const PrimaryButton = closure_6.PrimaryButton;
  const obj41 = { label: null, onPress: null, compact: true };
  const jsxs3 = obj3.jsxs;
  const View = tmp9.View;
  if (str) {
    obj41.label = t("home.startChat");
    obj41.onPress = function onPress() { /* body not rendered: F9940 */ };
    jsx3Result = jsx3(PrimaryButton, obj41);
    tmp14 = tmp12;
  } else {
    obj41.label = t("home.addProvider");
    obj41.onPress = function onPress() { /* body not rendered: F9941 */ };
    jsx3Result = jsx3(PrimaryButton, obj41);
    tmp14 = tmp12;
  }
  const items1 = [, ];
  items1[0] = jsx3Result;
  const obj42 = { label: t("home.chooseModel"), onPress() { /* body not rendered: F9942 */ }, variant: "secondary", compact: true };
  items1[1] = obj3.jsx(tmp14.PrimaryButton, obj42);
  obj40.children = items1;
  items[5] = jsxs3(View, obj40);
  const obj43 = { style: { flexDirection: "row", alignItems: "center", gap: tmp8.space.sm, flexWrap: "wrap" }, children: null };
  const obj44 = { tone: "neutral", label: null };
  const jsxs4 = obj3.jsxs;
  const View2 = tmp9.View;
  const jsx4 = obj3.jsx;
  const Tag = closure_9.Tag;
  const obj45 = { count: arr.length };
  obj44.label = t("home.providerCount", obj45);
  const items2 = [, , ];
  items2[0] = jsx4(Tag, obj44);
  const jsx5 = obj3.jsx;
  const Tag2 = closure_9.Tag;
  const obj46 = { tone: "neutral", label: t("home.modelCount", { count: reduced }) };
  items2[1] = jsx5(Tag2, obj46);
  const obj47 = { tone: "ok", dot: true, label: t("home.localBadge") };
  items2[2] = obj3.jsx(closure_9.Tag, obj47);
  obj43.children = items2;
  items[6] = jsxs4(View2, obj43);
  obj32.children = items;
  const items3 = [, , , , , ];
  items3[0] = jsxs2(Card, obj32);
  const obj48 = { title: t("home.quickTitle"), subtitle: t("home.quickHint") };
  items3[1] = obj3.jsx(closure_8.SectionTitle, obj48);
  const obj49 = { style: { flexDirection: "row", flexWrap: "wrap", gap: tmp8.space.sm }, children: closure_12.map(() => { /* body not rendered: F9943 */ }) };
  items3[2] = obj3.jsx(tmp9.View, obj49);
  const obj50 = { title: t("home.providersTitle"), subtitle: t("home.providersHint"), action: null };
  const jsx6 = obj3.jsx;
  const SectionTitle = closure_8.SectionTitle;
  const obj51 = { label: t("home.addProvider"), onPress() { /* body not rendered: F9944 */ } };
  obj50.action = obj3.jsx(closure_15, obj51);
  items3[3] = jsx6(SectionTitle, obj50);
  if (arr.length >= 0) {
    const obj52 = { style: null, children: null };
    const obj53 = { padding: null };
    obj53.padding = tmp8.space.lg;
    obj52.style = obj53;
    const obj54 = { style: null, children: null };
    const obj55 = { color: null, fontSize: null, textAlign: "center" };
    obj55.color = theme.colors.ink3;
    obj55.fontSize = theme.font.caption;
    obj54.style = obj55;
    const jsx8 = obj3.jsx;
    const Card2 = tmp7.Card;
    const jsx9 = obj3.jsx;
    const Text3 = tmp9.Text;
    obj54.children = t("home.noProviders");
    obj52.children = jsx9(Text3, obj54);
    jsx8Result = jsx8(Card2, obj52);
  } else {
    const obj56 = { style: null, children: null };
    const obj57 = { gap: null };
    obj57.gap = tmp8.space.sm;
    obj56.style = obj57;
    const jsx7 = obj3.jsx;
    const View3 = tmp9.View;
    obj56.children = arr.map(() => { /* body not rendered: F9945 */ });
    jsx8Result = jsx7(View3, obj56);
  }
  items3[4] = jsx8Result;
  const obj58 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro, textAlign: "center", marginTop: tmp8.space.lg }, children: t("home.footer") };
  items3[5] = obj3.jsx(tmp9.Text, obj58);
  obj1.children = items3;
  return jsxs(Screen, obj1);
}
