module.exports = function f71(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_13 = function processBackgroundImage() { /* body not rendered: F1751 */ };
  closure_14 = function processColorStops() { /* body not rendered: F1752 */ };
  closure_15 = function parseBackgroundImageCSSString() { /* body not rendered: F1753 */ };
  closure_16 = function parseRadialGradientCSSString() { /* body not rendered: F1754 */ };
  closure_17 = function parseLinearGradientCSSString() { /* body not rendered: F1755 */ };
  closure_18 = function parseColorStopsCSSString() { /* body not rendered: F1756 */ };
  closure_19 = function getDirectionForKeyword() { /* body not rendered: F1757 */ };
  closure_20 = function getAngleInDegrees() { /* body not rendered: F1758 */ };
  closure_21 = function splitGradients() { /* body not rendered: F1759 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F1760 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(62).default;
  closure_1 = /\n/g;
  closure_2 = /^(linear|radial)-gradient\(((?:\([^)]*\)|[^()])*)\)/;
  closure_3 = /,(?![^(]*\))/;
  closure_4 = /\s+/;
  closure_5 = /\S+\([^)]*\)|\S+/g;
  closure_6 = /\s+/g;
  closure_7 = /^to\s+(?:top|bottom|left|right)(?:\s+(?:top|bottom|left|right))?/i;
  closure_8 = /^([+-]?\d*\.?\d+)(deg|grad|rad|turn)$/i;
  closure_9 = { type: "angle", value: 180 };
  closure_10 = "ellipse";
  closure_11 = "farthest-corner";
  closure_12 = { top: "50%", left: "50%" };
}
