/* Metro-compatible numeric loader for this reconstructed tree.

Metro resolves module ids, not paths, so `require(594)` is the real call
shape in a production bundle. Each file under modules/ is a factory with
Metro's positional parameters.

Two shims keep the tree loadable under Node:

  HermesBuiltin -- the bytecode calls these as named builtins; Hermes had
  no JS-level spelling for them. Six appear in this bundle, all standard.
  shims         -- the React Native globals that a browser or runtime would
  have supplied.

Both are recorded rather than hidden: a module that needs them is a module
that is not yet complete, and the count is in MODULES.md.
 */
const fs = require('fs');
const path = require('path');

const HermesBuiltin = {
  // [...iterable]
  arraySpread: (iterable) => [...(iterable == null ? [] : iterable)],
  // fn.apply(thisArg, argsArray)
  apply: (fn, args, thisArg) => Reflect.apply(fn, thisArg === undefined ? undefined : thisArg, args || []),
  applyArguments: (fn, args, thisArg) => Reflect.apply(fn, thisArg, args || []),
  applyWithNewTarget: (fn, args, newTarget) =>
    Reflect.construct(fn, args || [], newTarget === undefined ? fn : newTarget),
  getMethod: (object, key) => object == null ? undefined : object[key],
  // Drives an async generator function given an initial next/return argument.
  spawnAsync: function* spawnAsync(asyncFn, thisArg, args) {
    yield* Reflect.apply(asyncFn, thisArg, args || []);
  },
};

const shims = {
  window: typeof window !== 'undefined' ? window : globalThis,
  self: typeof self !== 'undefined' ? self : globalThis,
  global: typeof globalThis !== 'undefined' ? globalThis : global,
  expo: globalThis.__expo || {},
};

const factories = new Map();
const instances = new Map();

function load(id) {
  if (instances.has(id)) return instances.get(id).exports;
  const file = path.join(__dirname, 'modules', `m${String(id).padStart(5, '0')}.js`);
  if (!fs.existsSync(file)) throw new Error(`module ${id} not reconstructed`);
  factories.set(id, require(file));
  const module = { exports: {} };
  instances.set(id, module);
  const entry = REGISTRY[String(id)] || {};
  const dependencyMap = entry.deps || [];
  const metroRequire = (reference) =>
    load(typeof reference === 'number' ? reference : dependencyMap[reference] ?? reference);
  factories.get(id)(shims.global, metroRequire, undefined, undefined, module, module.exports, dependencyMap);
  return module.exports;
}

const REGISTRY = require('./registry.json');

// Metro's factories run with these names already bound in scope. Expose them
// the way the original bundle did rather than requiring them.
globalThis.HermesBuiltin = HermesBuiltin;
for (const [name, value] of Object.entries(shims)) {
  if (!(name in globalThis)) globalThis[name] = value;
}

module.exports = { load, HermesBuiltin, shims, REGISTRY };
