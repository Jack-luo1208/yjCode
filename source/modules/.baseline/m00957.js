module.exports = function f959(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F6527 */ } };
  Object.defineProperty(exports, "StackToolbar", obj);
  const _module = require(958);
  const _module1 = require(975);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  const _module2 = require(978);
  const _module3 = require(982);
  const _module4 = require(984);
  const _module5 = require(986);
  const _module6 = require(956);
  tmp5.default.Button = _module.StackToolbarButton;
  ({ StackToolbarMenu: tmp5.default.Menu, StackToolbarMenuAction: tmp5.default.MenuAction } = _module2);
  tmp5.default.SearchBarSlot = _module3.StackToolbarSearchBarSlot;
  tmp5.default.Spacer = _module4.StackToolbarSpacer;
  tmp5.default.View = _module5.StackToolbarView;
  ({ StackToolbarLabel: tmp5.default.Label, StackToolbarIcon: tmp5.default.Icon, StackToolbarBadge: tmp5.default.Badge } = _module6);
}
