module.exports = function f1162(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_12 = function ChatListScreen() {

  let jsx2Result;
  let tmp3;
  let tmp5;
  let tmp6;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  closure_2 = closure_2.useRouter();
  const obj2 = closure_0;
  const state = closure_0.useState(() => {

  return closure_4.listConversations();

});
  [tmp3, ] = state;
  const state1 = obj2.useState("");
  [tmp5, tmp6] = state1;
  const focusEffect = closure_2.useFocusEffect(obj2.useCallback(() => { /* body not rendered: F9931 */ }, []));
  const items = [, ];
  items[0] = tmp5;
  items[1] = tmp3;
  const memo = obj2.useMemo(() => {

  const str = closure_5.trim();
  const formatted = str.toLowerCase();
  closure_129_0 = formatted;
  const arr = closure_3;
  if (formatted) {
    return arr.filter(() => {
  var arg0;

  const str = arg0.title;
  const formatted = str.toLowerCase();
  return formatted.includes(closure_0);

});
  } else {
    return arr;
  }

}, items);
  const tmp8 = closure_11;
  const obj1 = { title: t("chat.title"), subtitle: t("chat.sessionsTitle"), right: null, children: null };
  const jsxs = closure_11.jsxs;
  const Screen = closure_8.Screen;
  const obj12 = { label: t("chat.newChat"), onPress() {

  return closure_2.push("/chat/new");

}, variant: "secondary", compact: true, style: null };
  const tmp9 = closure_10;
  const obj13 = { minHeight: closure_10.MIN_TOUCH };
  obj12.style = obj13;
  obj1.right = closure_11.jsx(closure_7.PrimaryButton, obj12);
  const items1 = [, ];
  const obj14 = { value: tmp5, onChangeText: tmp6, placeholder: t("common.search"), placeholderTextColor: theme.colors.ink3, accessibilityLabel: t("common.search"), autoCapitalize: "none", autoCorrect: false, style: { minHeight: closure_10.MIN_TOUCH, borderRadius: closure_10.radius.control, borderWidth: 1, borderColor: theme.colors.line, backgroundColor: theme.colors.surface, color: theme.colors.ink, paddingHorizontal: closure_10.space.md, fontSize: theme.font.body } };
  items1[0] = closure_11.jsx(closure_1.TextInput, obj14);
  const obj = closure_2;
  if (memo.length >= 0) {
    const obj15 = { style: null, children: null };
    const obj16 = { padding: null };
    obj16.padding = tmp9.space.lg;
    obj15.style = obj16;
    const obj17 = { title: null, hint: null, actionLabel: null, onAction: null };
    const jsx2 = tmp8.jsx;
    const Card2 = closure_5.Card;
    const jsx3 = tmp8.jsx;
    const EmptyState = closure_6.EmptyState;
    obj17.title = t("chat.sessionsEmpty");
    obj17.hint = t("chat.emptyHint");
    obj17.actionLabel = t("chat.newChat");
    obj17.onAction = function onAction() {

  return closure_2.push("/chat/new");

};
    obj15.children = jsx3(EmptyState, obj17);
    jsx2Result = jsx2(Card2, obj15);
  } else {
    const obj18 = { style: null, children: null };
    const obj19 = { paddingHorizontal: null };
    obj19.paddingHorizontal = tmp9.space.lg;
    obj18.style = obj19;
    const jsx = tmp8.jsx;
    const Card = closure_5.Card;
    obj18.children = memo.map(() => { /* body not rendered: F9935 */ });
    jsx2Result = jsx(Card, obj18);
  }
  items1[1] = jsx2Result;
  obj1.children = items1;
  return jsxs(Screen, obj1);

};
  } catch (e) {
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_12;

};
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(50);
    closure_1 = require(300);
    closure_2 = require(599);
    closure_3 = require(1119);
    closure_4 = require(1122);
    closure_5 = require(1161);
    closure_6 = require(1157);
    closure_7 = require(1156);
    closure_8 = require(1158);
    closure_9 = require(1159);
    closure_10 = require(1121);
    closure_11 = require(227);
  }
}
