import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.window.ComposeUIViewController
import org.koin.core.KoinApplication
import platform.UIKit.UIViewController
import tech.kaustubhdeshpande.ganesh.root.App
import tech.kaustubhdeshpande.ganesh.util.LocalNativeViewFactory
import tech.kaustubhdeshpande.ganesh.util.NativeViewFactory
import tech.kaustubhdeshpande.ganesh.util.SwiftLibDependencyFactory
import tech.kaustubhdeshpande.ganesh.util.swiftLibDependenciesModule

fun MainViewController(nativeViewFactory: NativeViewFactory): UIViewController = ComposeUIViewController {
    CompositionLocalProvider(LocalNativeViewFactory provides nativeViewFactory) {
        App()
    }
}

// This is called on application started on Swift side
fun KoinApplication.provideSwiftLibDependencyFactory(factory: SwiftLibDependencyFactory) = run { modules(swiftLibDependenciesModule(factory)) }
