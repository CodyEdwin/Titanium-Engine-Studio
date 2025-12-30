# Titanium Engine & Studio

A professional-grade Java game engine and development suite built on LibGDX with AAA-level capabilities.

## Overview

Titanium Engine is a comprehensive game development platform designed for creating high-performance 3D games using Java. The engine provides a modern rendering pipeline, advanced physics simulation, and a full-featured integrated development environment (Titanium Studio).

## Features

### Engine Core
- **Rendering Pipeline**: PBR (Physically Based Rendering), HDR with tone mapping, cascaded shadow maps
- **Physics System**: Bullet Physics integration with rigid bodies, soft bodies, ragdolls, and vehicle physics
- **Audio Engine**: 3D positional audio, HRTF support, environmental reverb
- **Networking**: Client-server architecture with client-side prediction and lag compensation
- **AI System**: Behavior trees, finite state machines, steering behaviors
- **Entity Component System**: High-performance ECS for large-scale worlds

### Development Suite (Titanium Studio)
- **Level Editor**: Drag-and-drop scene building with gizmo controls
- **Material Editor**: Visual PBR material editing with live preview
- **Animation Editor**: Keyframe animation and skeletal editing
- **Particle Editor**: Visual particle system design
- **Shader Editor**: GLSL coding with live compilation
- **Audio Editor**: Waveform editing and mixing
- **AI Behavior Editor**: Visual behavior tree creation
- **Profiler**: Real-time performance monitoring
- **Version Control**: Git integration
- **Build System**: Multi-platform deployment

## Requirements

- **Java**: JDK 17 or higher
- **Gradle**: 8.4 or higher
- **Operating System**: Windows 10+, macOS 10.15+, or Linux

## Quick Start

### Building the Project

```bash
# Clone or download the project
cd titanium-studio

# Build all modules
./gradlew build

# Run the studio
./gradlew :studio-ui:run
```

### Creating Your First Project

1. Open Titanium Studio
2. Select "File > New Project"
3. Choose a template (Empty, 3D Platformer, First-Person)
4. Configure project settings
5. Click "Create"

### Basic Engine Usage

```java
import com.titanium.engine.*;

public class Main {
    public static void main(String[] args) {
        // Create engine configuration
        EngineConfiguration config = EngineConfiguration.builder()
            .gameName("My Game")
            .resolution(1920, 1080)
            .build();

        // Initialize and start the engine
        TitaniumEngine engine = TitaniumEngine.getInstance();
        engine.initialize(config);

        // Create a simple application
        new Lwjgl3Application(engine, config);
    }
}
```

## Project Structure

```
titanium-studio/
├── engine-core/           # Core engine with LibGDX modifications
├── engine-desktop/        # Desktop platform implementation (LWJGL3, Vulkan)
├── engine-android/        # Android platform support
├── engine-ios/            # iOS platform support ( RoboVM )
├── studio-ui/             # JavaFX-based development suite
├── studio-tools/          # Shared editor tool logic
├── common/                # Common utilities
├── gradle/wrapper/        # Gradle wrapper
└── build.gradle           # Root build configuration
```

## Documentation

- **Engine Documentation**: [docs/engine.md](docs/engine.md)
- **API Reference**: [docs/api.md](docs/api.md)
- **Tutorial**: [docs/tutorials/getting-started.md](docs/tutorials/getting-started.md)
- **Examples**: [examples/](examples/)

## Dependencies

### Core Libraries
- LibGDX 1.12.1 - Game framework
- LWJGL 3.3.1 - Native windowing and OpenGL/Vulkan
- Bullet Physics - Physics simulation
- JMonkeyEngine - 3D utilities (optional)

### Editor Libraries
- JavaFX 17 - UI framework
- RSyntaxTextArea - Code editing
- JGit - Version control
- GraphStream - Graph visualization

### Build
- Gradle 8.4 - Build automation

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## Acknowledgments

- LibGDX team for the excellent game framework
- LWJGL team for native bindings
- Bullet Physics team for the physics engine
- JavaFX team for the UI framework

## Contact

- **Website**: https://titanium-engine.dev
- **Issues**: https://github.com/titanium-engine/studio/issues
- **Discord**: https://discord.gg/titanium-engine
