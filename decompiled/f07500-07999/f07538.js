function MeScreen() {
  let activeModelId;
  let arr;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  ({ activeProviderId: closure_2, activeModelId } = app);
  closure_3 = closure_2.useRouter();
  const state = closure_0.useState([]);
  [arr, ] = state;
  const focusEffect = closure_2.useFocusEffect(closure_0.useCallback(function() { /* body not rendered: F9968 */ }, []));
  const found = arr.find(function() { /* body not rendered: F9969 */ });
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
  const obj1 = { title: t("me.title"), subtitle: t("me.subtitle"), children: null };
  const jsxs = closure_11.jsxs;
  const Screen = closure_7.Screen;
  const obj16 = { tone: "brand", style: null, children: null };
  const tmp6 = closure_10;
  const obj17 = { padding: closure_10.space.xl, gap: closure_10.space.md };
  obj16.style = obj17;
  const tmp7 = closure_1;
  const obj18 = { style: { flexDirection: "row", alignItems: "center", gap: closure_10.space.sm }, children: null };
  const jsxs2 = closure_11.jsxs;
  const Card = closure_5.Card;
  const jsxs3 = closure_11.jsxs;
  const View = closure_1.View;
  const items = [, ];
  const obj19 = { style: { flex: 1, color: theme.colors.ink, fontSize: theme.font.h2, fontWeight: "700" }, children: t("me.currentModel") };
  items[0] = closure_11.jsx(closure_1.Text, obj19);
  let str3 = "warn";
  const jsx = closure_11.jsx;
  const Tag = closure_9.Tag;
  if (str) {
    str3 = "ok";
  }
  const obj20 = { tone: str3, dot: true, label: null };
  let str4 = "me.modelMissing";
  if (str) {
    str4 = "me.modelReady";
  }
  obj20.label = t(str4);
  items[1] = jsx(Tag, obj20);
  obj18.children = items;
  const items1 = [, , , ];
  items1[0] = jsxs3(View, obj18);
  const obj21 = { style: { color: theme.colors.ink, fontSize: theme.font.body, fontWeight: "600" }, numberOfLines: 2, children: null };
  let tResult = str;
  const jsx2 = obj3.jsx;
  const Text = tmp7.Text;
  if (!str) {
    tResult = t("me.noModel");
  }
  obj21.children = tResult;
  items1[1] = jsx2(Text, obj21);
  const obj22 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: null };
  let str6 = "me.noModelHint";
  const jsx3 = obj3.jsx;
  const Text2 = tmp7.Text;
  if (str) {
    str6 = "me.modelHint";
  }
  obj22.children = t(str6);
  items1[2] = jsx3(Text2, obj22);
  const obj23 = { label: t("me.switchModel"), onPress() { /* body not rendered: F9970 */ }, variant: "secondary", compact: true };
  items1[3] = obj3.jsx(closure_6.PrimaryButton, obj23);
  obj16.children = items1;
  const items2 = [, , , ];
  items2[0] = jsxs2(Card, obj16);
  const obj24 = { title: t("me.workspaceTitle"), first: true };
  items2[1] = obj3.jsx(closure_8.SectionTitle, obj24);
  const obj25 = { style: { gap: tmp6.space.sm }, children: closure_12.map(function() { /* body not rendered: F9971 */ }) };
  items2[2] = obj3.jsx(tmp7.View, obj25);
  const obj26 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro, textAlign: "center", marginTop: tmp6.space.lg }, children: t("me.footer") };
  items2[3] = obj3.jsx(tmp7.Text, obj26);
  obj1.children = items2;
  return jsxs(Screen, obj1);
}
