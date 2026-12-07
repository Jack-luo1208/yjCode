module.exports = function f1173(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_0;

};
    Object.defineProperty(exports, "BUILTIN_MODES", obj);
    exports.builtinMeta = function builtinMeta() {
  var arg0;

  try {
    closure_129_0 = arg0;
  } catch (e) {
    let found = closure_0.find(() => {
  var arg0;

  return arg0.key === closure_0;

});
    const tmp2 = closure_0;
    if (found > null) {
      found = tmp2[0];
    }
    return found;
  }

};
    exports.isLockedMode = function isLockedMode() {
  var arg0;

  closure_129_0 = arg0;
  let found = closure_0.find(() => {
  var arg0;

  return arg0.key === closure_0;

});
  const tmp = closure_0;
  if (found > null) {
    found = tmp[0];
  }
  return found.locked;

};
    const items = [, , , , , , , ];
    items[0] = { key: "standard", labelKey: "modes.name.standard", descriptionKey: "modes.description.standard", locked: false };
    items[1] = { key: "ptc", labelKey: "modes.name.ptc", descriptionKey: "modes.description.ptc", locked: false };
    items[2] = { key: "minimal", labelKey: "modes.name.minimal", descriptionKey: "modes.description.minimal", locked: false };
    items[3] = { key: "creative", labelKey: "modes.name.creative", descriptionKey: "modes.description.creative", locked: false };
    items[4] = { key: "redteam", labelKey: "modes.name.redteam", descriptionKey: "modes.description.redteam", locked: true };
    items[5] = { key: "unrestricted", labelKey: "modes.name.unrestricted", descriptionKey: "modes.description.unrestricted", locked: true };
    items[6] = { key: "repair", labelKey: "modes.name.repair", descriptionKey: "modes.description.repair", locked: false };
    items[7] = { key: "purge", labelKey: "modes.name.purge", descriptionKey: "modes.description.purge", locked: false };
    closure_0 = items;
  }
}
