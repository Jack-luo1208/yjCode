module.exports = function f66(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let hwbToRgb;
  try {
    closure_1 = function hslToRgb() { /* body not rendered: F1722 */ };
    hwbToRgb = function hwbToRgb() { /* body not rendered: F1723 */ };
  } catch (e) {
    closure_2 = hwbToRgb;
    closure_5 = function call() { /* body not rendered: F1724 */ };
    closure_6 = function callModern() { /* body not rendered: F1725 */ };
    closure_7 = function callWithSlashSeparator() { /* body not rendered: F1726 */ };
    closure_8 = function commaSeparatedCall() { /* body not rendered: F1727 */ };
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    closure_0 = map;
    closure_3 = "[-+]?\\d*\\.?\\d+";
    closure_4 = "[-+]?\\d*\\.?\\d+%";
    module.exports = function normalizeColor() {
  var arg0;

  if (typeof arg0 === "number") {
    if (arg0 >>> 0 >= arg0) {
      if (arg0 >= 0) {
        if (arg0 <= 4294967295) {
          return arg0;
        }
      }
    }
    return null;
  } else if (typeof arg0 !== "string") {
    return null;
  } else {
    const obj = closure_0;
    if (closure_0.has(arg0)) {
      const value = obj.get(arg0);
      obj.delete(arg0);
      const result = obj.set(arg0, value);
      return value;
    } else {
      let tmp3;
      let tmp = closure_9;
      if (closure_9 >= undefined) {
        const tmp68 = closure_5(closure_3, closure_3, closure_3);
        const tmp74 = closure_8(closure_3, closure_3, closure_3, closure_3);
        const _HermesInternal = HermesInternal;
        const combined = tmp68 + "|" + tmp74 + "|" + closure_7(closure_3, closure_3, closure_3, closure_3);
        const obj1 = { rgb: null, rgba: null, hsl: null, hsla: null, hwb: null, hex3: null, hex4: null, hex6: null, hex8: null };
        const _RegExp = RegExp;
        const _HermesInternal2 = HermesInternal;
        const self = this;
        const self2 = this;
        const regExp = new RegExp("rgb(" + combined + ")");
        obj1.rgb = regExp;
        const _RegExp2 = RegExp;
        const _HermesInternal3 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const regExp1 = new RegExp("rgba(" + combined + ")");
        obj1.rgba = regExp1;
        const _RegExp3 = RegExp;
        const self5 = this;
        const self6 = this;
        const regExp2 = new RegExp("hsl" + closure_5(closure_3, closure_4, closure_4));
        obj1.hsl = regExp2;
        const _RegExp4 = RegExp;
        const tmp95 = closure_8(closure_3, closure_4, closure_4, closure_3);
        const _HermesInternal4 = HermesInternal;
        const self7 = this;
        const self8 = this;
        const regExp3 = new RegExp("hsla(" + tmp95 + "|" + closure_7(closure_3, closure_4, closure_4, closure_3) + ")");
        obj1.hsla = regExp3;
        const _RegExp5 = RegExp;
        const tmp104 = closure_6(closure_3, closure_4, closure_4);
        const _HermesInternal5 = HermesInternal;
        const self9 = this;
        const self10 = this;
        const regExp4 = new RegExp("hwb(" + tmp104 + "|" + closure_7(closure_3, closure_4, closure_4, closure_3) + ")");
        obj1.hwb = regExp4;
        obj1.hex3 = /^#([0-9a-fA-F]{1})([0-9a-fA-F]{1})([0-9a-fA-F]{1})$/;
        obj1.hex4 = /^#([0-9a-fA-F]{1})([0-9a-fA-F]{1})([0-9a-fA-F]{1})([0-9a-fA-F]{1})$/;
        obj1.hex6 = /^#([0-9a-fA-F]{6})$/;
        obj1.hex8 = /^#([0-9a-fA-F]{8})$/;
        closure_9 = obj1;
        tmp = obj1;
      }
      const hex6 = tmp.hex6;
      const match = hex6.exec(arg0);
      if (match) {
        const _parseInt12 = parseInt;
        tmp3 = parseInt(`${tmp2[1]}ff`, 16) >>> 0;
      } else {
        tmp3 = 2597139199;
        switch (arg0) {
          case "transparent":
          {
            tmp3 = 0;
            if (tmp3 > null) {
              const rgba = tmp.rgba;
              let match1 = rgba.exec(arg0);
              if (!match1) {
                const rgb = tmp.rgb;
                match1 = rgb.exec(arg0);
              }
              if (match1) {
                if (match1[9] < undefined) {
                  const _parseInt9 = parseInt;
                  const parsed = parseInt(match1[9], 10);
                  let num67 = 0;
                  if (parsed >= 0) {
                    num67 = parsed;
                    if (parsed > 255) {
                      num67 = 255;
                    }
                  }
                  const _parseInt10 = parseInt;
                  const tmp52 = num67 << 24;
                  const parsed1 = parseInt(match1[10], 10);
                  let num70 = 0;
                  if (parsed1 >= 0) {
                    num70 = parsed1;
                    if (parsed1 > 255) {
                      num70 = 255;
                    }
                  }
                  const _parseInt11 = parseInt;
                  const tmp54 = num70 << 16;
                  const parsed2 = parseInt(match1[11], 10);
                  let num73 = 0;
                  if (parsed2 >= 0) {
                    num73 = parsed2;
                    if (parsed2 > 255) {
                      num73 = 255;
                    }
                  }
                  const _parseFloat16 = parseFloat;
                  const tmp56 = num73 << 8;
                  const parsed3 = parseFloat(match1[12]);
                  let num76 = 0;
                  if (parsed3 >= 0) {
                    num76 = 255;
                    if (parsed3 <= 1) {
                      const _Math5 = Math;
                      num76 = Math.round(parsed3 * 255);
                    }
                  }
                  tmp3 = (tmp52 | tmp54 | tmp56 | num76) >>> 0;
                } else if (match1[5] < undefined) {
                  const _parseInt6 = parseInt;
                  const parsed4 = parseInt(match1[5], 10);
                  let num53 = 0;
                  if (parsed4 >= 0) {
                    num53 = parsed4;
                    if (parsed4 > 255) {
                      num53 = 255;
                    }
                  }
                  const _parseInt7 = parseInt;
                  const tmp44 = num53 << 24;
                  const parsed5 = parseInt(match1[6], 10);
                  let num56 = 0;
                  if (parsed5 >= 0) {
                    num56 = parsed5;
                    if (parsed5 > 255) {
                      num56 = 255;
                    }
                  }
                  const _parseInt8 = parseInt;
                  const tmp46 = num56 << 16;
                  const parsed6 = parseInt(match1[7], 10);
                  let num59 = 0;
                  if (parsed6 >= 0) {
                    num59 = parsed6;
                    if (parsed6 > 255) {
                      num59 = 255;
                    }
                  }
                  const _parseFloat15 = parseFloat;
                  const tmp48 = num59 << 8;
                  const parsed7 = parseFloat(match1[8]);
                  let num62 = 0;
                  if (parsed7 >= 0) {
                    num62 = 255;
                    if (parsed7 <= 1) {
                      const _Math4 = Math;
                      num62 = Math.round(parsed7 * 255);
                    }
                  }
                  tmp3 = (tmp44 | tmp46 | tmp48 | num62) >>> 0;
                } else {
                  const _parseInt13 = parseInt;
                  const parsed8 = parseInt(match1[2], 10);
                  let num42 = 0;
                  if (parsed8 >= 0) {
                    num42 = parsed8;
                    if (parsed8 > 255) {
                      num42 = 255;
                    }
                  }
                  const _parseInt4 = parseInt;
                  const tmp38 = num42 << 24;
                  const parsed9 = parseInt(match1[3], 10);
                  let num44 = 0;
                  if (parsed9 >= 0) {
                    num44 = parsed9;
                    if (parsed9 > 255) {
                      num44 = 255;
                    }
                  }
                  const _parseInt5 = parseInt;
                  const tmp40 = num44 << 16;
                  const parsed10 = parseInt(match1[4], 10);
                  let num47 = 0;
                  if (parsed10 >= 0) {
                    num47 = parsed10;
                    if (parsed10 > 255) {
                      num47 = 255;
                    }
                  }
                  tmp3 = (tmp38 | tmp40 | num47 << 8 | 255) >>> 0;
                }
              } else {
                const hex3 = tmp.hex3;
                const match2 = hex3.exec(arg0);
                if (match2) {
                  const _parseInt3 = parseInt;
                  tmp3 = parseInt(match2[1] + match2[1] + match2[2] + match2[2] + match2[3] + match2[3] + "ff", 16) >>> 0;
                } else {
                  const hex8 = tmp.hex8;
                  const match3 = hex8.exec(arg0);
                  if (match3) {
                    const _parseInt2 = parseInt;
                    tmp3 = parseInt(match3[1], 16) >>> 0;
                  } else {
                    const hex4 = tmp.hex4;
                    const match4 = hex4.exec(arg0);
                    if (match4) {
                      const _parseInt = parseInt;
                      tmp3 = parseInt(match4[1] + match4[1] + match4[2] + match4[2] + match4[3] + match4[3] + match4[4] + match4[4], 16) >>> 0;
                    } else {
                      const hsl = tmp.hsl;
                      const match5 = hsl.exec(arg0);
                      if (match5) {
                        const _parseFloat12 = parseFloat;
                        const _parseFloat13 = parseFloat;
                        const result1 = parseFloat(match5[1]) % 360;
                        const parsed11 = parseFloat(match5[2]);
                        let num33 = 0;
                        const tmp30 = closure_1;
                        if (parsed11 >= 0) {
                          num33 = 1;
                          if (parsed11 <= 100) {
                            num33 = parsed11 / 100;
                          }
                        }
                        const _parseFloat14 = parseFloat;
                        const parsed12 = parseFloat(match5[3]);
                        let num35 = 0;
                        if (parsed12 >= 0) {
                          num35 = 1;
                          if (parsed12 <= 100) {
                            num35 = parsed12 / 100;
                          }
                        }
                        tmp3 = (tmp30((result1 + 360) % 360 / 360, num33, num35) | 255) >>> 0;
                      } else {
                        const hsla = tmp.hsla;
                        const match6 = hsla.exec(arg0);
                        if (match6) {
                          if (match6[6] < undefined) {
                            const _parseFloat8 = parseFloat;
                            const _parseFloat9 = parseFloat;
                            const result2 = parseFloat(match6[6]) % 360;
                            const parsed13 = parseFloat(match6[7]);
                            let num24 = 0;
                            const tmp23 = closure_1;
                            if (parsed13 >= 0) {
                              num24 = 1;
                              if (parsed13 <= 100) {
                                num24 = parsed13 / 100;
                              }
                            }
                            const _parseFloat10 = parseFloat;
                            const parsed14 = parseFloat(match6[8]);
                            let num26 = 0;
                            if (parsed14 >= 0) {
                              num26 = 1;
                              if (parsed14 <= 100) {
                                num26 = parsed14 / 100;
                              }
                            }
                            const _parseFloat11 = parseFloat;
                            const tmp23Result = tmp23((result2 + 360) % 360 / 360, num24, num26);
                            const parsed15 = parseFloat(match6[9]);
                            let num28 = 0;
                            if (parsed15 >= 0) {
                              num28 = 255;
                              if (parsed15 <= 1) {
                                const _Math3 = Math;
                                num28 = Math.round(parsed15 * 255);
                              }
                            }
                            tmp3 = (tmp23Result | num28) >>> 0;
                          } else {
                            const _parseFloat19 = parseFloat;
                            const _parseFloat20 = parseFloat;
                            const result3 = parseFloat(match6[2]) % 360;
                            const parsed16 = parseFloat(match6[3]);
                            let num16 = 0;
                            const tmp116 = closure_1;
                            if (parsed16 >= 0) {
                              num16 = 1;
                              if (parsed16 <= 100) {
                                num16 = parsed16 / 100;
                              }
                            }
                            const _parseFloat6 = parseFloat;
                            const parsed17 = parseFloat(match6[4]);
                            let num17 = 0;
                            if (parsed17 >= 0) {
                              num17 = 1;
                              if (parsed17 <= 100) {
                                num17 = parsed17 / 100;
                              }
                            }
                            const _parseFloat7 = parseFloat;
                            const tmp116Result = tmp116((result3 + 360) % 360 / 360, num16, num17);
                            const parsed18 = parseFloat(match6[5]);
                            let num19 = 0;
                            if (parsed18 >= 0) {
                              num19 = 255;
                              if (parsed18 <= 1) {
                                const _Math2 = Math;
                                num19 = Math.round(parsed18 * 255);
                              }
                            }
                            tmp3 = (tmp116Result | num19) >>> 0;
                          }
                        } else {
                          const hwb = tmp.hwb;
                          const match7 = hwb.exec(arg0);
                          tmp3 = null;
                          if (match7) {
                            if (match7[5] < undefined) {
                              const _parseFloat2 = parseFloat;
                              const _parseFloat3 = parseFloat;
                              const result4 = parseFloat(match7[5]) % 360;
                              const parsed19 = parseFloat(match7[6]);
                              let num8 = 0;
                              const tmp13 = closure_2;
                              if (parsed19 >= 0) {
                                num8 = 1;
                                if (parsed19 <= 100) {
                                  num8 = parsed19 / 100;
                                }
                              }
                              const _parseFloat4 = parseFloat;
                              const parsed20 = parseFloat(match7[7]);
                              let num10 = 0;
                              if (parsed20 >= 0) {
                                num10 = 1;
                                if (parsed20 <= 100) {
                                  num10 = parsed20 / 100;
                                }
                              }
                              const _parseFloat5 = parseFloat;
                              const tmp13Result = tmp13((result4 + 360) % 360 / 360, num8, num10);
                              const parsed21 = parseFloat(match7[8]);
                              let num12 = 0;
                              if (parsed21 >= 0) {
                                num12 = 255;
                                if (parsed21 <= 1) {
                                  const _Math = Math;
                                  num12 = Math.round(parsed21 * 255);
                                }
                              }
                              tmp3 = (tmp13Result | num12) >>> 0;
                            } else {
                              const _parseFloat17 = parseFloat;
                              const _parseFloat18 = parseFloat;
                              const result5 = parseFloat(match7[2]) % 360;
                              const parsed22 = parseFloat(match7[3]);
                              let num2 = 0;
                              const tmp112 = closure_2;
                              if (parsed22 >= 0) {
                                num2 = 1;
                                if (parsed22 <= 100) {
                                  num2 = parsed22 / 100;
                                }
                              }
                              const _parseFloat = parseFloat;
                              const parsed23 = parseFloat(match7[4]);
                              let num3 = 0;
                              if (parsed23 >= 0) {
                                num3 = 1;
                                if (parsed23 <= 100) {
                                  num3 = parsed23 / 100;
                                }
                              }
                              tmp3 = (tmp112((result5 + 360) % 360 / 360, num2, num3) | 255) >>> 0;
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            break;
          }
          case "aliceblue":
          {
            tmp3 = 4042850303;
            break;
          }
          case "antiquewhite":
          {
            tmp3 = 4209760255;
            break;
          }
          case "aqua":
          {
            tmp3 = 16777215;
            break;
          }
          case "aquamarine":
          {
            tmp3 = 2147472639;
            break;
          }
          case "azure":
          {
            tmp3 = 4043309055;
            break;
          }
          case "beige":
          {
            tmp3 = 4126530815;
            break;
          }
          case "bisque":
          {
            tmp3 = 4293182719;
            break;
          }
          case "black":
          {
            tmp3 = 255;
            break;
          }
          case "blanchedalmond":
          {
            tmp3 = 4293643775;
            break;
          }
          case "blue":
          {
            tmp3 = 65535;
            break;
          }
          case "blueviolet":
          {
            tmp3 = 2318131967;
            break;
          }
          case "brown":
          {
            tmp3 = 2771004159;
            break;
          }
          case "burlywood":
          {
            tmp3 = 3736635391;
            break;
          }
          case "burntsienna":
          {
            tmp3 = 3934150143;
            break;
          }
          case "cadetblue":
          {
            tmp3 = 1604231423;
            break;
          }
          case "chartreuse":
          {
            tmp3 = 2147418367;
            break;
          }
          case "chocolate":
          {
            tmp3 = 3530104575;
            break;
          }
          case "coral":
          {
            tmp3 = 4286533887;
            break;
          }
          case "cornflowerblue":
          {
            tmp3 = 1687547391;
            break;
          }
          case "cornsilk":
          {
            tmp3 = 4294499583;
            break;
          }
          case "crimson":
          {
            tmp3 = 3692313855;
            break;
          }
          case "cyan":
          {
            tmp3 = 16777215;
            break;
          }
          case "darkblue":
          {
            tmp3 = 35839;
            break;
          }
          case "darkcyan":
          {
            tmp3 = 9145343;
            break;
          }
          case "darkgoldenrod":
          {
            tmp3 = 3095792639;
            break;
          }
          case "darkgray":
          {
            tmp3 = 2846468607;
            break;
          }
          case "darkgreen":
          {
            tmp3 = 6553855;
            break;
          }
          case "darkgrey":
          {
            tmp3 = 2846468607;
            break;
          }
          case "darkkhaki":
          {
            tmp3 = 3182914559;
            break;
          }
          case "darkmagenta":
          {
            tmp3 = 2332068863;
            break;
          }
          case "darkolivegreen":
          {
            tmp3 = 1433087999;
            break;
          }
          case "darkorange":
          {
            tmp3 = 4287365375;
            break;
          }
          case "darkorchid":
          {
            tmp3 = 2570243327;
            break;
          }
          case "darkred":
          {
            tmp3 = 2332033279;
            break;
          }
          case "darksalmon":
          {
            tmp3 = 3918953215;
            break;
          }
          case "darkseagreen":
          {
            tmp3 = 2411499519;
            break;
          }
          case "darkslateblue":
          {
            tmp3 = 1211993087;
            break;
          }
          case "darkslategray":
          {
            tmp3 = 793726975;
            break;
          }
          case "darkslategrey":
          {
            tmp3 = 793726975;
            break;
          }
          case "darkturquoise":
          {
            tmp3 = 13554175;
            break;
          }
          case "darkviolet":
          {
            tmp3 = 2483082239;
            break;
          }
          case "deeppink":
          {
            tmp3 = 4279538687;
            break;
          }
          case "deepskyblue":
          {
            tmp3 = 12582911;
            break;
          }
          case "dimgray":
          {
            tmp3 = 1768516095;
            break;
          }
          case "dimgrey":
          {
            tmp3 = 1768516095;
            break;
          }
          case "dodgerblue":
          {
            tmp3 = 512819199;
            break;
          }
          case "firebrick":
          {
            tmp3 = 2988581631;
            break;
          }
          case "floralwhite":
          {
            tmp3 = 4294635775;
            break;
          }
          case "forestgreen":
          {
            tmp3 = 579543807;
            break;
          }
          case "fuchsia":
          {
            tmp3 = 4278255615;
            break;
          }
          case "gainsboro":
          {
            tmp3 = 3705462015;
            break;
          }
          case "ghostwhite":
          {
            tmp3 = 4177068031;
            break;
          }
          case "gold":
          {
            tmp3 = 4292280575;
            break;
          }
          case "goldenrod":
          {
            tmp3 = 3668254975;
            break;
          }
          case "gray":
          {
            tmp3 = 2155905279;
            break;
          }
          case "green":
          {
            tmp3 = 8388863;
            break;
          }
          case "greenyellow":
          {
            tmp3 = 2919182335;
            break;
          }
          case "grey":
          {
            tmp3 = 2155905279;
            break;
          }
          case "honeydew":
          {
            tmp3 = 4043305215;
            break;
          }
          case "hotpink":
          {
            tmp3 = 4285117695;
            break;
          }
          case "indianred":
          {
            tmp3 = 3445382399;
            break;
          }
          case "indigo":
          {
            tmp3 = 1258324735;
            break;
          }
          case "ivory":
          {
            tmp3 = 4294963455;
            break;
          }
          case "khaki":
          {
            tmp3 = 4041641215;
            break;
          }
          case "lavender":
          {
            tmp3 = 3873897215;
            break;
          }
          case "lavenderblush":
          {
            tmp3 = 4293981695;
            break;
          }
          case "lawngreen":
          {
            tmp3 = 2096890111;
            break;
          }
          case "lemonchiffon":
          {
            tmp3 = 4294626815;
            break;
          }
          case "lightblue":
          {
            tmp3 = 2916673279;
            break;
          }
          case "lightcoral":
          {
            tmp3 = 4034953471;
            break;
          }
          case "lightcyan":
          {
            tmp3 = 3774873599;
            break;
          }
          case "lightgoldenrodyellow":
          {
            tmp3 = 4210742015;
            break;
          }
          case "lightgray":
          {
            tmp3 = 3553874943;
            break;
          }
          case "lightgreen":
          {
            tmp3 = 2431553791;
            break;
          }
          case "lightgrey":
          {
            tmp3 = 3553874943;
            break;
          }
          case "lightpink":
          {
            tmp3 = 4290167295;
            break;
          }
          case "lightsalmon":
          {
            tmp3 = 4288707327;
            break;
          }
          case "lightseagreen":
          {
            tmp3 = 548580095;
            break;
          }
          case "lightskyblue":
          {
            tmp3 = 2278488831;
            break;
          }
          case "lightslategray":
          {
            tmp3 = 2005441023;
            break;
          }
          case "lightslategrey":
          {
            tmp3 = 2005441023;
            break;
          }
          case "lightsteelblue":
          {
            tmp3 = 2965692159;
            break;
          }
          case "lightyellow":
          {
            tmp3 = 4294959359;
            break;
          }
          case "lime":
          {
            tmp3 = 16711935;
            break;
          }
          case "limegreen":
          {
            tmp3 = 852308735;
            break;
          }
          case "linen":
          {
            tmp3 = 4210091775;
            break;
          }
          case "magenta":
          {
            tmp3 = 4278255615;
            break;
          }
          case "maroon":
          {
            tmp3 = 2147483903;
            break;
          }
          case "mediumaquamarine":
          {
            tmp3 = 1724754687;
            break;
          }
          case "mediumblue":
          {
            tmp3 = 52735;
            break;
          }
          case "mediumorchid":
          {
            tmp3 = 3126187007;
            break;
          }
          case "mediumpurple":
          {
            tmp3 = 2473647103;
            break;
          }
          case "mediumseagreen":
          {
            tmp3 = 1018393087;
            break;
          }
          case "mediumslateblue":
          {
            tmp3 = 2070474495;
            break;
          }
          case "mediumspringgreen":
          {
            tmp3 = 16423679;
            break;
          }
          case "mediumturquoise":
          {
            tmp3 = 1221709055;
            break;
          }
          case "mediumvioletred":
          {
            tmp3 = 3340076543;
            break;
          }
          case "midnightblue":
          {
            tmp3 = 421097727;
            break;
          }
          case "mintcream":
          {
            tmp3 = 4127193855;
            break;
          }
          case "mistyrose":
          {
            tmp3 = 4293190143;
            break;
          }
          case "moccasin":
          {
            tmp3 = 4293178879;
            break;
          }
          case "navajowhite":
          {
            tmp3 = 4292783615;
            break;
          }
          case "navy":
          {
            tmp3 = 33023;
            break;
          }
          case "oldlace":
          {
            tmp3 = 4260751103;
            break;
          }
          case "olive":
          {
            tmp3 = 2155872511;
            break;
          }
          case "olivedrab":
          {
            tmp3 = 1804477439;
            break;
          }
          case "orange":
          {
            tmp3 = 4289003775;
            break;
          }
          case "orangered":
          {
            tmp3 = 4282712319;
            break;
          }
          case "orchid":
          {
            tmp3 = 3664828159;
            break;
          }
          case "palegoldenrod":
          {
            tmp3 = 4008225535;
            break;
          }
          case "palegreen":
          {
            tmp3 = 2566625535;
            break;
          }
          case "paleturquoise":
          {
            tmp3 = 2951671551;
            break;
          }
          case "palevioletred":
          {
            tmp3 = 3681588223;
            break;
          }
          case "papayawhip":
          {
            tmp3 = 4293907967;
            break;
          }
          case "peachpuff":
          {
            tmp3 = 4292524543;
            break;
          }
          case "peru":
          {
            tmp3 = 3448061951;
            break;
          }
          case "pink":
          {
            tmp3 = 4290825215;
            break;
          }
          case "plum":
          {
            tmp3 = 3718307327;
            break;
          }
          case "powderblue":
          {
            tmp3 = 2967529215;
            break;
          }
          case "purple":
          {
            tmp3 = 2147516671;
            break;
          }
          case "rebeccapurple":
          {
            tmp3 = 1714657791;
            break;
          }
          case "red":
          {
            tmp3 = 4278190335;
            break;
          }
          case "rosybrown":
          {
            tmp3 = 3163525119;
            break;
          }
          case "royalblue":
          {
            tmp3 = 1097458175;
            break;
          }
          case "saddlebrown":
          {
            tmp3 = 2336560127;
            break;
          }
          case "salmon":
          {
            tmp3 = 4202722047;
            break;
          }
          case "sandybrown":
          {
            tmp3 = 4104413439;
            break;
          }
          case "seagreen":
          {
            tmp3 = 780883967;
            break;
          }
          case "seashell":
          {
            tmp3 = 4294307583;
            break;
          }
          case "sienna":
          {
            tmp3 = 2689740287;
            break;
          }
          case "silver":
          {
            tmp3 = 3233857791;
            break;
          }
          case "skyblue":
          {
            tmp3 = 2278484991;
            break;
          }
          case "slateblue":
          {
            tmp3 = 1784335871;
            break;
          }
          case "slategray":
          {
            tmp3 = 1887473919;
            break;
          }
          case "slategrey":
          {
            tmp3 = 1887473919;
            break;
          }
          case "snow":
          {
            tmp3 = 4294638335;
            break;
          }
          case "springgreen":
          {
            tmp3 = 16744447;
            break;
          }
          case "steelblue":
          {
            tmp3 = 1182971135;
            break;
          }
          case "tan":
          {
            tmp3 = 3535047935;
            break;
          }
          case "teal":
          {
            tmp3 = 8421631;
            break;
          }
          case "thistle":
          {
            tmp3 = 3636451583;
            break;
          }
          case "tomato":
          {
            tmp3 = 4284696575;
            break;
          }
          case "turquoise":
          {
            tmp3 = 1088475391;
            break;
          }
          case "violet":
          {
            tmp3 = 4001558271;
            break;
          }
          case "wheat":
          {
            tmp3 = 4125012991;
            break;
          }
          case "white":
          {
            tmp3 = 4294967295;
            break;
          }
          case "whitesmoke":
          {
            tmp3 = 4126537215;
            break;
          }
          case "yellow":
          {
            tmp3 = 4294902015;
            break;
          }
          case "yellowgreen":
          {
            break;
          }
          default:
          {
            tmp3 = null;
            break;
          }
        }
      }
      if (obj.size >= 1024) {
        const _delete = obj.delete;
        const iter = obj.keys();
        _delete(iter.next().value);
      }
      const result6 = obj.set(arg0, tmp3);
      return tmp3;
    }
  }

};
  }
}
