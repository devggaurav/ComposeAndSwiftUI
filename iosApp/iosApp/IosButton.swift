//
//  IosButton.swift
//  iosApp
//
//  Created by Gaurav chauhan on 11/02/26.
//

import SwiftUI
import ComposeApp

class IOSNativeViewFactory: NativeViewFactory {
    static var shared = IOSNativeViewFactory()
    func createButtonView(label: String, onClick: @escaping () -> Void) -> UIViewController {
       let view = IosButton(label: label, action: onClick)
        return UIHostingController(rootView: view)
    }
    
    func createButtonView(label: String, action: @escaping () -> Void) -> some View {
        IosButton(label: label, action: action)
    }
}

struct IosButton: View {
    var label : String
    var action : () -> Void
    
    var body: some View {
        Button(action: action){
            Text(label).font(.headline)
        }
    }
}


