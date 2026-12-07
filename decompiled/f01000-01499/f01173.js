function f1173(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(arg5, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F7547 */ };
    Object.defineProperty(arg5, "BUILTIN_MODES", obj);
    arg5.builtinMeta = function builtinMeta() { /* body not rendered: F7545 */ };
    arg5.isLockedMode = function isLockedMode() { /* body not rendered: F7546 */ };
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
